package com.acme.finance.leasing.paymentschedule.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledPaymentScheduleRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledPaymentScheduleRecord item = ScheduledPaymentScheduleRecords.newScheduledPaymentScheduleRecord("code-563", "label-392");
        ScheduledPaymentScheduleRecordView view = ScheduledPaymentScheduleRecordViews.toScheduledPaymentScheduleRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledPaymentScheduleRecordViews.toScheduledPaymentScheduleRecordViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
