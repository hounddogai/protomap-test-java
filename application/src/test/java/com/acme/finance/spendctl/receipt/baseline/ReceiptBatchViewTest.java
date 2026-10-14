package com.acme.finance.spendctl.receipt.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReceiptBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReceiptBatch item = ReceiptBatches.newReceiptBatch("code-355", "title-360");
        ReceiptBatchView view = ReceiptBatchViews.toReceiptBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReceiptBatchViews.toReceiptBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
