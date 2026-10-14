package com.acme.finance.leasing.paymentschedule.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PaymentScheduleRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PaymentScheduleRequest item = PaymentScheduleRequests.newPaymentScheduleRequest("code-84", "label-257");
        PaymentScheduleRequestView view = PaymentScheduleRequestViews.toPaymentScheduleRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PaymentScheduleRequestViews.toPaymentScheduleRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
