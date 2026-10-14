package com.acme.finance.fpna.scenario.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScenarioReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScenarioReservation item = ScenarioReservations.newScenarioReservation("code-29", "title-639");
        ScenarioReservationView view = ScenarioReservationViews.toScenarioReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScenarioReservationViews.toScenarioReservationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
