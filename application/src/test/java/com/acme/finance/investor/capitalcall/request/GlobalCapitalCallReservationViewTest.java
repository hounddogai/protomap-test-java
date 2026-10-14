package com.acme.finance.investor.capitalcall.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalCapitalCallReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalCapitalCallReservation item = GlobalCapitalCallReservations.newGlobalCapitalCallReservation("code-428", "title-463");
        GlobalCapitalCallReservationView view = GlobalCapitalCallReservationViews.toGlobalCapitalCallReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalCapitalCallReservationViews.toGlobalCapitalCallReservationViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
