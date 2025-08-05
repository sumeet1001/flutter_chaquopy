import 'package:flutter/services.dart';

class MyMethodChannelService {
  static const platform = MethodChannel('my_method_channel');

  static Future<String> helloWorld() async {
    try {
      return await platform.invokeMethod('hello_world');
    } on PlatformException catch (e) {
      return 'Failed to invoke Python method: ${e.message}';
    }
  }
}
