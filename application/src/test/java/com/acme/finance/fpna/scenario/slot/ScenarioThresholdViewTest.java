package com.acme.finance.fpna.scenario.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScenarioThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScenarioThreshold item = ScenarioThresholds.newScenarioThreshold("code-369", "name-26");
        ScenarioThresholdView view = ScenarioThresholdViews.toScenarioThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScenarioThresholdViews.toScenarioThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
