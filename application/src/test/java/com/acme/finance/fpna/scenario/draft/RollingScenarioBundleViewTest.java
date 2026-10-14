package com.acme.finance.fpna.scenario.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingScenarioBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingScenarioBundle item = RollingScenarioBundles.newRollingScenarioBundle("code-211", "title-3");
        RollingScenarioBundleView view = RollingScenarioBundleViews.toRollingScenarioBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingScenarioBundleViews.toRollingScenarioBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
