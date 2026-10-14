package com.acme.finance.leasing.paymentschedule.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedPaymentScheduleBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedPaymentScheduleBatch item = BatchedPaymentScheduleBatches.newBatchedPaymentScheduleBatch("code-623", "name-591");
        BatchedPaymentScheduleBatchView view = BatchedPaymentScheduleBatchViews.toBatchedPaymentScheduleBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedPaymentScheduleBatchViews.toBatchedPaymentScheduleBatchViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
