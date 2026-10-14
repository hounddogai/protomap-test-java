package com.acme.finance.leasing.paymentschedule.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PaymentScheduleReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PaymentScheduleReservation item = PaymentScheduleReservations.newPaymentScheduleReservation("code-246", "title-553");
        PaymentScheduleReservationView view = PaymentScheduleReservationViews.toPaymentScheduleReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PaymentScheduleReservationViews.toPaymentScheduleReservationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
