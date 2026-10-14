package com.acme.finance.revrec.deferral.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DeferralReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DeferralReservation item = DeferralReservations.newDeferralReservation("code-660", "title-222");
        DeferralReservationView view = DeferralReservationViews.toDeferralReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DeferralReservationViews.toDeferralReservationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
