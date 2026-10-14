package com.acme.finance.leasing.paymentschedule.schedulerequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PaymentScheduleCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PaymentScheduleCycle item = PaymentScheduleCycles.newPaymentScheduleCycle("code-274", "title-519");
        PaymentScheduleCycleView view = PaymentScheduleCycleViews.toPaymentScheduleCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PaymentScheduleCycleViews.toPaymentScheduleCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
