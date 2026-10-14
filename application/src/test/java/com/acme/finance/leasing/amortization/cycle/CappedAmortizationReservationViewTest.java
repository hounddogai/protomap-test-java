package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedAmortizationReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedAmortizationReservation item = CappedAmortizationReservations.newCappedAmortizationReservation("code-21", "label-952");
        CappedAmortizationReservationView view = CappedAmortizationReservationViews.toCappedAmortizationReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedAmortizationReservationViews.toCappedAmortizationReservationViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
