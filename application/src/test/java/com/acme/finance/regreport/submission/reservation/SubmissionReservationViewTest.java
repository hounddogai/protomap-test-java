package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SubmissionReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SubmissionReservation item = SubmissionReservations.newSubmissionReservation("code-114", "name-594");
        SubmissionReservationView view = SubmissionReservationViews.toSubmissionReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SubmissionReservationViews.toSubmissionReservationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
