package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledConsolidationReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledConsolidationReservation item = ScheduledConsolidationReservations.newScheduledConsolidationReservation("code-695", "label-13");
        ScheduledConsolidationReservationView view = ScheduledConsolidationReservationViews.toScheduledConsolidationReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledConsolidationReservationViews.toScheduledConsolidationReservationViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
