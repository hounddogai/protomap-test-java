package com.acme.finance.leasing.paymentschedule.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PaymentScheduleRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PaymentScheduleRollup item = PaymentScheduleRollups.newPaymentScheduleRollup("code-700", "title-799");
        PaymentScheduleRollupView view = PaymentScheduleRollupViews.toPaymentScheduleRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PaymentScheduleRollupViews.toPaymentScheduleRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
