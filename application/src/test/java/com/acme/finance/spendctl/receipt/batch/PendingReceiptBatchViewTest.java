package com.acme.finance.spendctl.receipt.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingReceiptBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingReceiptBatch item = PendingReceiptBatches.newPendingReceiptBatch("code-712", "name-664");
        PendingReceiptBatchView view = PendingReceiptBatchViews.toPendingReceiptBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingReceiptBatchViews.toPendingReceiptBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
