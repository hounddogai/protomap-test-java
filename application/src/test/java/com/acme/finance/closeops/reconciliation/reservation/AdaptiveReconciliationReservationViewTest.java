package com.acme.finance.closeops.reconciliation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveReconciliationReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveReconciliationReservation item = AdaptiveReconciliationReservations.newAdaptiveReconciliationReservation("code-151", "title-190");
        AdaptiveReconciliationReservationView view = AdaptiveReconciliationReservationViews.toAdaptiveReconciliationReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveReconciliationReservationViews.toAdaptiveReconciliationReservationViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
