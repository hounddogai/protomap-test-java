package com.acme.finance.spendctl.receipt.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultReceiptBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultReceiptBundle item = DefaultReceiptBundles.newDefaultReceiptBundle("code-258", "title-984");
        DefaultReceiptBundleView view = DefaultReceiptBundleViews.toDefaultReceiptBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultReceiptBundleViews.toDefaultReceiptBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
