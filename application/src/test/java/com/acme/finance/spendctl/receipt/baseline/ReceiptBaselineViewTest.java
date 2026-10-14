package com.acme.finance.spendctl.receipt.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReceiptBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReceiptBaseline item = ReceiptBaselines.newReceiptBaseline("code-255", "label-723");
        ReceiptBaselineView view = ReceiptBaselineViews.toReceiptBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReceiptBaselineViews.toReceiptBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
