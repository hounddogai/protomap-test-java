package com.acme.finance.spendctl.receipt.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReceiptMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReceiptMetric item = ReceiptMetrics.newReceiptMetric("code-578", "label-224");
        ReceiptMetricView view = ReceiptMetricViews.toReceiptMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReceiptMetricViews.toReceiptMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
