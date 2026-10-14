package com.acme.finance.leasing.paymentschedule.scheduleslot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PaymentSchedulePlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PaymentSchedulePlan item = PaymentSchedulePlans.newPaymentSchedulePlan("code-192", "name-984");
        PaymentSchedulePlanView view = PaymentSchedulePlanViews.toPaymentSchedulePlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PaymentSchedulePlanViews.toPaymentSchedulePlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
