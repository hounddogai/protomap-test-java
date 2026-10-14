package com.acme.finance.leasing.paymentschedule.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PaymentScheduleWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PaymentScheduleWindow item = PaymentScheduleWindows.newPaymentScheduleWindow("code-381", "name-774");
        PaymentScheduleWindowView view = PaymentScheduleWindowViews.toPaymentScheduleWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PaymentScheduleWindowViews.toPaymentScheduleWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
