package com.acme.finance.investor.nav.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedNavThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedNavThreshold item = WeightedNavThresholds.newWeightedNavThreshold("code-732", "label-898");
        WeightedNavThresholdView view = WeightedNavThresholdViews.toWeightedNavThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedNavThresholdViews.toWeightedNavThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
