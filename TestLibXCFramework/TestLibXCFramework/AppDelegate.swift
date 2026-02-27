//
//  AppDelegate.swift
//  TestLibXCFramework
//
//  Created by Vikas Soni on 27/02/26.
//
import UIKit
import Shared

class AppDelegate: NSObject, UIApplicationDelegate {
    func application(
        _ application: UIApplication,
        didFinishLaunchingWithOptions launchOptions: [UIApplication.LaunchOptionsKey: Any]? = nil
    ) -> Bool {
        SDKInitializer().doInit(
            environment: Environment.dev,
            headers: [:],
            platformModule: IosModuleKt.iosModule
        )
        return true
    }
}
