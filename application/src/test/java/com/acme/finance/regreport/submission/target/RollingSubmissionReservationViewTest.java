package com.acme.finance.regreport.submission.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingSubmissionReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingSubmissionReservation item = RollingSubmissionReservations.newRollingSubmissionReservation("code-506", "label-504");
        RollingSubmissionReservationView view = RollingSubmissionReservationViews.toRollingSubmissionReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingSubmissionReservationViews.toRollingSubmissionReservationViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
