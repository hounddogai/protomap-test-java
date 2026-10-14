package com.acme.finance.fpna.scenario.scenariotemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingScenarioCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingScenarioCycle item = RollingScenarioCycles.newRollingScenarioCycle("code-86", "name-933");
        RollingScenarioCycleView view = RollingScenarioCycleViews.toRollingScenarioCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingScenarioCycleViews.toRollingScenarioCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
