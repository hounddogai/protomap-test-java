package com.acme.finance.fpna.scenario.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScenarioSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScenarioSummary item = ScenarioSummaries.newScenarioSummary("code-928", "name-135");
        ScenarioSummaryView view = ScenarioSummaryViews.toScenarioSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScenarioSummaryViews.toScenarioSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
