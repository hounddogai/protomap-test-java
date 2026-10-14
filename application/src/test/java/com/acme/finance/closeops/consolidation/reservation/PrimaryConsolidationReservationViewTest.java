package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryConsolidationReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryConsolidationReservation item = PrimaryConsolidationReservations.newPrimaryConsolidationReservation("code-809", "name-819");
        PrimaryConsolidationReservationView view = PrimaryConsolidationReservationViews.toPrimaryConsolidationReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryConsolidationReservationViews.toPrimaryConsolidationReservationViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
