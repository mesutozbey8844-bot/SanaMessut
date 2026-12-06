package com.sanamessut.app;

import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;

import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    private static final int BRAND_BLUE = Color.rgb(37, 99, 235);
    private SystemTtsPlugin systemTts;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applySystemBarColors();
    }

    private void applySystemBarColors() {
        Window window = getWindow();
        window.setStatusBarColor(BRAND_BLUE);
        window.setNavigationBarColor(BRAND_BLUE);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            window.setStatusBarContrastEnforced(false);
            window.setNavigationBarContrastEnforced(false);
        }
        window.getDecorView().setSystemUiVisibility(
            window.getDecorView().getSystemUiVisibility()
                & ~(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR)
        );
    }

    @Override
    public void onStart() {
        super.onStart();
        // Sistem TTS köprüsünü WebView'e bir kez bağla.
        if (systemTts == null) {
            WebView webView = this.bridge.getWebView();
            systemTts = new SystemTtsPlugin(this, webView);
            webView.addJavascriptInterface(systemTts, "SystemTts");
        }
    }

    @Override
    public void onDestroy() {
        if (systemTts != null) {
            systemTts.shutdown();
        }
        super.onDestroy();
    }
}
