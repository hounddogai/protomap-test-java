package com.acme.finance.spendctl.receipt.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReceiptBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReceiptBundle item = ReceiptBundles.newReceiptBundle("code-486", "label-767");
        ReceiptBundleView view = ReceiptBundleViews.toReceiptBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReceiptBundleViews.toReceiptBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
