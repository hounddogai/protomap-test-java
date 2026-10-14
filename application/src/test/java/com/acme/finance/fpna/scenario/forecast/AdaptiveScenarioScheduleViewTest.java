package com.acme.finance.fpna.scenario.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveScenarioScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveScenarioSchedule item = AdaptiveScenarioSchedules.newAdaptiveScenarioSchedule("code-652", "name-855");
        AdaptiveScenarioScheduleView view = AdaptiveScenarioScheduleViews.toAdaptiveScenarioScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveScenarioScheduleViews.toAdaptiveScenarioScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
