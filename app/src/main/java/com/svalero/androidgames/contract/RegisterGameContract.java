package com.svalero.androidgames.contract;

import com.svalero.androidgames.domain.Game;

import java.time.LocalDate;

public interface RegisterGameContract {

    interface Model {
        interface onRegisterListener {
            void onRegisterSuccess(Game game);
            void onRegisterError(String message);
        }
        void registerGame(Game game, onRegisterListener listener);
    }

    interface View {
        void showMessage(String message);
        void showError(String message);
        void showValidationError(String message);
    }

    interface Presenter {
        void registerGame(String name, String description, String type, LocalDate releaseDate,
                          float price, String category);
    }
}
