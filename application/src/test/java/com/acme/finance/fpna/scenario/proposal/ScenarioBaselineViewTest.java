package com.acme.finance.fpna.scenario.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScenarioBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScenarioBaseline item = ScenarioBaselines.newScenarioBaseline("code-970", "name-362");
        ScenarioBaselineView view = ScenarioBaselineViews.toScenarioBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScenarioBaselineViews.toScenarioBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
