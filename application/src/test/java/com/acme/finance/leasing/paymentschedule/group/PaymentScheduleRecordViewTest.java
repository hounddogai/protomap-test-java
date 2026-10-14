package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PaymentScheduleRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PaymentScheduleRecord item = PaymentScheduleRecords.newPaymentScheduleRecord("code-216", "label-137");
        PaymentScheduleRecordView view = PaymentScheduleRecordViews.toPaymentScheduleRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PaymentScheduleRecordViews.toPaymentScheduleRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
