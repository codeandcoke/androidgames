package com.svalero.androidgames.contract;

import com.svalero.androidgames.domain.Game;

import java.util.List;

public interface GameListContract {

    interface Model {
        interface OnLoadListener {
            void onLoadSuccess(List<Game> games);
            void onLoadError(String message);
        }
        void loadGames(OnLoadListener listener);
    }

    interface View {
        void showGames(List<Game> games);
        void showMessage(String message);
        void showError(String message);
    }

    interface Presenter {
        void loadGames();
    }
}
