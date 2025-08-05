import 'package:flutter/material.dart';
import 'package:flutter_chaquopy/method_channel.dart';

class Home extends StatelessWidget {
  const Home({super.key});

  void helloWorld(BuildContext context) async {
    final result = await MyMethodChannelService.helloWorld();
    ScaffoldMessenger.of(context).showSnackBar(SnackBar(content: Text(result)));
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: Center(
        child: ElevatedButton(
          onPressed: () => helloWorld(context),
          child: const Text("Run Python Function"),
        ),
      ),
    );
  }
}
