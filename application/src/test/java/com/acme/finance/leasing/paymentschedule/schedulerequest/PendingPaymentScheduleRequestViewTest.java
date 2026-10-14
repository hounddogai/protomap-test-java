package com.acme.finance.leasing.paymentschedule.schedulerequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingPaymentScheduleRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingPaymentScheduleRequest item = PendingPaymentScheduleRequests.newPendingPaymentScheduleRequest("code-919", "title-801");
        PendingPaymentScheduleRequestView view = PendingPaymentScheduleRequestViews.toPendingPaymentScheduleRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingPaymentScheduleRequestViews.toPendingPaymentScheduleRequestViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
