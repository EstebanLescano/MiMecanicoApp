package com.eal.mimecanico.AuthService;

import androidx.annotation.NonNull;

import com.eal.mimecanico.clients.Client;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AuthService {

    public void login(String username, String password) {
        ApiService api = Client.getClient().create(ApiService.class);

        LoginRequest request = new LoginRequest(username, password);

        api.login(request).enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                if (response.isSuccessful()) {
                    // Éxito: obtuviste el token
                    String token = response.body().getToken();
                    System.out.println("Token recibido: " + token);
                    // Aquí lo podrías guardar en SharedPreferences
                } else {
                    // Error HTTP (401, 403, etc.)
                    System.out.println("Error: " + response.code());
                }
            }

            @Override
            public void onFailure(@NonNull Call<LoginResponse> call, @NonNull Throwable t) {

                t.printStackTrace();
            }
        });
    }
}

