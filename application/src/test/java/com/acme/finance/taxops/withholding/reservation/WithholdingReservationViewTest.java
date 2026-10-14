package com.acme.finance.taxops.withholding.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WithholdingReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WithholdingReservation item = WithholdingReservations.newWithholdingReservation("code-168", "name-854");
        WithholdingReservationView view = WithholdingReservationViews.toWithholdingReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WithholdingReservationViews.toWithholdingReservationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
