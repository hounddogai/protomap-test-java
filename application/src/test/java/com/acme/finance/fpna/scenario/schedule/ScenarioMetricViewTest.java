package com.acme.finance.fpna.scenario.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScenarioMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScenarioMetric item = ScenarioMetrics.newScenarioMetric("code-629", "title-378");
        ScenarioMetricView view = ScenarioMetricViews.toScenarioMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScenarioMetricViews.toScenarioMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
