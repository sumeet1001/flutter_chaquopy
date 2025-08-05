package com.example.flutter_chaquopy

import com.chaquo.python.Python
import com.chaquo.python.android.AndroidPlatform
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.plugin.common.MethodChannel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : FlutterActivity(){
    private val CHANNEL = "my_method_channel"
    private lateinit var python: Python
    private lateinit var pythonModule: com.chaquo.python.PyObject
    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)
        if (!Python.isStarted()) {
            Python.start(AndroidPlatform(this))
        }
        python = Python.getInstance()
        pythonModule = python.getModule("main")

        MethodChannel(flutterEngine.dartExecutor.binaryMessenger, CHANNEL).setMethodCallHandler { call, result ->
            when (call.method) {
                "hello_world" -> {
                    handleAsyncCall(result) {
                        pythonModule.callAttr("hello_world",).toString()
                    }
                }
                else -> {
                    result.notImplemented()
                }
            }
        }
    }
    private fun handleAsyncCall(result: MethodChannel.Result, pythonCall: suspend () -> String) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val pythonResult = pythonCall()
                withContext(Dispatchers.Main) {
                    result.success(pythonResult)
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    result.error("PYTHON_ERROR", "Error executing Python function: ${e.message}", e.toString())
                }
            }
        }
    }
}
