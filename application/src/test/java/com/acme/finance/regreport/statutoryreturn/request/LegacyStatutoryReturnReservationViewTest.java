package com.acme.finance.regreport.statutoryreturn.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyStatutoryReturnReservation item = LegacyStatutoryReturnReservations.newLegacyStatutoryReturnReservation("code-638", "name-120");
        LegacyStatutoryReturnReservationView view = LegacyStatutoryReturnReservationViews.toLegacyStatutoryReturnReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyStatutoryReturnReservationViews.toLegacyStatutoryReturnReservationViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
