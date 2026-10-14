package com.acme.finance.taxops.nexus.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NexusReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NexusReservation item = NexusReservations.newNexusReservation("code-92", "label-480");
        NexusReservationView view = NexusReservationViews.toNexusReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NexusReservationViews.toNexusReservationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
