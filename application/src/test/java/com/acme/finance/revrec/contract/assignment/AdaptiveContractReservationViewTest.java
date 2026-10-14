package com.acme.finance.revrec.contract.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveContractReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveContractReservation item = AdaptiveContractReservations.newAdaptiveContractReservation("code-779", "label-944");
        AdaptiveContractReservationView view = AdaptiveContractReservationViews.toAdaptiveContractReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveContractReservationViews.toAdaptiveContractReservationViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
