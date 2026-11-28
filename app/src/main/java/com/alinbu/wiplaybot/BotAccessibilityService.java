package com.alinbu.wiplaybot;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.graphics.Path;
import android.os.Build;

public class BotAccessibilityService extends AccessibilityService {

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        // WiPlay oynasini kuzatish keyingi bosqichda qo'shiladi.
    }

    @Override
    public void onInterrupt() {
    }

    public void tap(float x, float y) {
        if (Build.VERSION.SDK_INT >= 24) {
            Path path = new Path();
            path.moveTo(x, y);

            android.accessibilityservice.GestureDescription gesture =
                new android.accessibilityservice.GestureDescription.Builder()
                .addStroke(new android.accessibilityservice.GestureDescription.StrokeDescription(
                    path, 0, 100))
                .build();

            dispatchGesture(gesture, null, null);
        }
    }
}
