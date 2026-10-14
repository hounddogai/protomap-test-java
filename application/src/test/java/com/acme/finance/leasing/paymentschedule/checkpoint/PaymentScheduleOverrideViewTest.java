package com.acme.finance.leasing.paymentschedule.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PaymentScheduleOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PaymentScheduleOverride item = PaymentScheduleOverrides.newPaymentScheduleOverride("code-343", "title-815");
        PaymentScheduleOverrideView view = PaymentScheduleOverrideViews.toPaymentScheduleOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PaymentScheduleOverrideViews.toPaymentScheduleOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
