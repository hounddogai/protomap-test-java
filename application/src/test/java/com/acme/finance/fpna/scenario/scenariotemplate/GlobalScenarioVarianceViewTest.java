package com.acme.finance.fpna.scenario.scenariotemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalScenarioVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalScenarioVariance item = GlobalScenarioVariances.newGlobalScenarioVariance("code-986", "label-310");
        GlobalScenarioVarianceView view = GlobalScenarioVarianceViews.toGlobalScenarioVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalScenarioVarianceViews.toGlobalScenarioVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
