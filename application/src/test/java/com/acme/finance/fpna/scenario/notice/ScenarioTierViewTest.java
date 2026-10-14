package com.acme.finance.fpna.scenario.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScenarioTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScenarioTier item = ScenarioTiers.newScenarioTier("code-777", "label-366");
        ScenarioTierView view = ScenarioTierViews.toScenarioTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScenarioTierViews.toScenarioTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
