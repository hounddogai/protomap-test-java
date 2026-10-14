package com.acme.finance.fpna.scenario.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedScenarioPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedScenarioPlan item = WeightedScenarioPlans.newWeightedScenarioPlan("code-539", "title-247");
        WeightedScenarioPlanView view = WeightedScenarioPlanViews.toWeightedScenarioPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedScenarioPlanViews.toWeightedScenarioPlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
