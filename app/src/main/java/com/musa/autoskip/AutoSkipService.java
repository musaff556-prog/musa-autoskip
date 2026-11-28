package com.musa.autoskip;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

public class AutoSkipService extends AccessibilityService {
    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) return;
        clickSkip(root);
    }

    private void clickSkip(AccessibilityNodeInfo node) {
        if (node == null) return;

        CharSequence text = node.getText();
        CharSequence desc = node.getContentDescription();

        String value = ((text == null ? "" : text.toString()) + " " +
                (desc == null ? "" : desc.toString())).toLowerCase();

        if (value.contains("skip") || value.contains("close ad")) {
            if (node.isClickable()) {
                node.performAction(AccessibilityNodeInfo.ACTION_CLICK);
                return;
            }
        }

        for (int i = 0; i < node.getChildCount(); i++) {
            clickSkip(node.getChild(i));
        }
    }

    @Override
    public void onInterrupt() {}
}
