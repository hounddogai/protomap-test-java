package com.acme.finance.leasing.paymentschedule.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PaymentScheduleSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PaymentScheduleSlot item = PaymentScheduleSlots.newPaymentScheduleSlot("code-529", "name-743");
        PaymentScheduleSlotView view = PaymentScheduleSlotViews.toPaymentScheduleSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PaymentScheduleSlotViews.toPaymentScheduleSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
