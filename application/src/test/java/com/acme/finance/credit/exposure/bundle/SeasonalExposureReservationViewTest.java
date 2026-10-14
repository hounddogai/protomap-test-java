package com.acme.finance.credit.exposure.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalExposureReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalExposureReservation item = SeasonalExposureReservations.newSeasonalExposureReservation("code-210", "title-355");
        SeasonalExposureReservationView view = SeasonalExposureReservationViews.toSeasonalExposureReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalExposureReservationViews.toSeasonalExposureReservationViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
