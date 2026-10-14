package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedConsolidationEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedConsolidationEstimate item = WeightedConsolidationEstimates.newWeightedConsolidationEstimate("code-284", "label-548");
        WeightedConsolidationEstimateView view = WeightedConsolidationEstimateViews.toWeightedConsolidationEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedConsolidationEstimateViews.toWeightedConsolidationEstimateViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
