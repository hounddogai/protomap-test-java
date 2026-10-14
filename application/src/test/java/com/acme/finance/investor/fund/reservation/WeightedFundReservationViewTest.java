package com.acme.finance.investor.fund.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedFundReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedFundReservation item = WeightedFundReservations.newWeightedFundReservation("code-176", "title-396");
        WeightedFundReservationView view = WeightedFundReservationViews.toWeightedFundReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedFundReservationViews.toWeightedFundReservationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
