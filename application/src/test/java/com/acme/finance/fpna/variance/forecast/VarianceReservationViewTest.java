package com.acme.finance.fpna.variance.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class VarianceReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        VarianceReservation item = VarianceReservations.newVarianceReservation("code-836", "name-642");
        VarianceReservationView view = VarianceReservationViews.toVarianceReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, VarianceReservationViews.toVarianceReservationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
