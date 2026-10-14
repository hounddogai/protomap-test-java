package com.acme.finance.closeops.consolidation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ConsolidationReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ConsolidationReservation item = ConsolidationReservations.newConsolidationReservation("code-763", "label-454");
        ConsolidationReservationView view = ConsolidationReservationViews.toConsolidationReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ConsolidationReservationViews.toConsolidationReservationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
