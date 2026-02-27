//
//  ContentView.swift
//  TestLibXCFramework
//
//  Created by Vikas Soni on 27/02/26.
//

import SwiftUI
import Shared

struct ContentView: View {
    @State private var users: [User] = []          // Kotlin User objects bridged to Swift
    @State private var errorMessage: String? = nil
    
    var body: some View {
        NavigationView {
            VStack {
                if let error = errorMessage {
                    Text("Error: \(error)")
                        .foregroundColor(.red)
                        .padding()
                }
                
                List(users, id: \.id) { user in
                    VStack(alignment: .leading) {
                        Text(user.name)
                            .font(.headline)
                        Text(user.email)
                            .font(.subheadline)
                            .foregroundColor(.secondary)
                    }
                }
                
                Button(action: {
                    fetchUsers()
                }) {
                    Label("Fetch Users", systemImage: "person.3")
                }
                .padding()
            }
            .navigationTitle("SDK Demo")
        }
    }
    
    private func fetchUsers() {
        Task {
            do {
                let response = try await ApiRequestBuilder()
                    .endpoint(name: Endpoints().GET_USERS)
                    .execute()
                
                if let success = response as? ApiResponseSuccess {
                    if let data = success.data as? [User] {
                        DispatchQueue.main.async {
                            self.users = data
                            self.errorMessage = nil
                        }
                    } else {
                        DispatchQueue.main.async {
                            self.errorMessage = "Unexpected data format"
                        }
                    }
                } else if let error = response as? ApiResponseError {
                    DispatchQueue.main.async {
                        self.errorMessage = "Error \(error.code): \(error.message)"
                    }
                }
            } catch {
                DispatchQueue.main.async {
                    self.errorMessage = "Exception: \(error.localizedDescription)"
                }
            }
        }
    }
}

#Preview {
    ContentView()
}
