package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedAmortizationReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedAmortizationReservation item = WeightedAmortizationReservations.newWeightedAmortizationReservation("code-556", "title-580");
        WeightedAmortizationReservationView view = WeightedAmortizationReservationViews.toWeightedAmortizationReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedAmortizationReservationViews.toWeightedAmortizationReservationViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
