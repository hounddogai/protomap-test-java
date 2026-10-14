package com.acme.finance.investor.capitalcall.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalCapitalCallReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalCapitalCallReservation item = SeasonalCapitalCallReservations.newSeasonalCapitalCallReservation("code-670", "name-509");
        SeasonalCapitalCallReservationView view = SeasonalCapitalCallReservationViews.toSeasonalCapitalCallReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalCapitalCallReservationViews.toSeasonalCapitalCallReservationViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
