package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedPlanVersionTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedPlanVersionTier item = WeightedPlanVersionTiers.newWeightedPlanVersionTier("code-764", "title-419");
        WeightedPlanVersionTierView view = WeightedPlanVersionTierViews.toWeightedPlanVersionTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedPlanVersionTierViews.toWeightedPlanVersionTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
