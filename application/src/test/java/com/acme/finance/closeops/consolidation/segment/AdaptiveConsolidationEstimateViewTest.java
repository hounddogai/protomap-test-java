package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveConsolidationEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveConsolidationEstimate item = AdaptiveConsolidationEstimates.newAdaptiveConsolidationEstimate("code-561", "title-303");
        AdaptiveConsolidationEstimateView view = AdaptiveConsolidationEstimateViews.toAdaptiveConsolidationEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveConsolidationEstimateViews.toAdaptiveConsolidationEstimateViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
