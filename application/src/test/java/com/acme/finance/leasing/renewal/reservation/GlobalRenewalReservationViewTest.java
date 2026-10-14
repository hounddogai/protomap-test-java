package com.acme.finance.leasing.renewal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalRenewalReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalRenewalReservation item = GlobalRenewalReservations.newGlobalRenewalReservation("code-828", "label-17");
        GlobalRenewalReservationView view = GlobalRenewalReservationViews.toGlobalRenewalReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalRenewalReservationViews.toGlobalRenewalReservationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
