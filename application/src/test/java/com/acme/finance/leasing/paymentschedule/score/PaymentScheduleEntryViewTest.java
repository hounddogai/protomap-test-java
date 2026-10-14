package com.acme.finance.leasing.paymentschedule.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PaymentScheduleEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PaymentScheduleEntry item = PaymentScheduleEntries.newPaymentScheduleEntry("code-35", "name-29");
        PaymentScheduleEntryView view = PaymentScheduleEntryViews.toPaymentScheduleEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PaymentScheduleEntryViews.toPaymentScheduleEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
