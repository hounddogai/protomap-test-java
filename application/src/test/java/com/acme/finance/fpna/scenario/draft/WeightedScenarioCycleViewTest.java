package com.acme.finance.fpna.scenario.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedScenarioCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedScenarioCycle item = WeightedScenarioCycles.newWeightedScenarioCycle("code-610", "label-177");
        WeightedScenarioCycleView view = WeightedScenarioCycleViews.toWeightedScenarioCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedScenarioCycleViews.toWeightedScenarioCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
