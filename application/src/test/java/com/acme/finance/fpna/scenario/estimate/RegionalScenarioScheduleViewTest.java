package com.acme.finance.fpna.scenario.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalScenarioScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalScenarioSchedule item = RegionalScenarioSchedules.newRegionalScenarioSchedule("code-96", "label-688");
        RegionalScenarioScheduleView view = RegionalScenarioScheduleViews.toRegionalScenarioScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalScenarioScheduleViews.toRegionalScenarioScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
