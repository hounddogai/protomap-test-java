package com.acme.finance.leasing.paymentschedule.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PaymentScheduleClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PaymentScheduleClaim item = PaymentScheduleClaims.newPaymentScheduleClaim("code-159", "title-61");
        PaymentScheduleClaimView view = PaymentScheduleClaimViews.toPaymentScheduleClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PaymentScheduleClaimViews.toPaymentScheduleClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
