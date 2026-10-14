package com.acme.finance.leasing.paymentschedule.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PaymentScheduleItemViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PaymentScheduleItem item = PaymentScheduleItems.newPaymentScheduleItem("code-323", "name-623");
        PaymentScheduleItemView view = PaymentScheduleItemViews.toPaymentScheduleItemView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PaymentScheduleItemViews.toPaymentScheduleItemViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
