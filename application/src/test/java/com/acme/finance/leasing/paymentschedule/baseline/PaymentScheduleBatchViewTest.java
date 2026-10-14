package com.acme.finance.leasing.paymentschedule.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PaymentScheduleBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PaymentScheduleBatch item = PaymentScheduleBatches.newPaymentScheduleBatch("code-783", "name-762");
        PaymentScheduleBatchView view = PaymentScheduleBatchViews.toPaymentScheduleBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PaymentScheduleBatchViews.toPaymentScheduleBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
