package com.acme.finance.cashmgmt.forecast.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedForecastReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedForecastReservation item = WeightedForecastReservations.newWeightedForecastReservation("code-287", "label-566");
        WeightedForecastReservationView view = WeightedForecastReservationViews.toWeightedForecastReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedForecastReservationViews.toWeightedForecastReservationViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
