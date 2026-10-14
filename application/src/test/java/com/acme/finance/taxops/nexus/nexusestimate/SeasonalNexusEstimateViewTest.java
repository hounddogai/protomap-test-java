package com.acme.finance.taxops.nexus.nexusestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalNexusEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalNexusEstimate item = SeasonalNexusEstimates.newSeasonalNexusEstimate("code-60", "label-123");
        SeasonalNexusEstimateView view = SeasonalNexusEstimateViews.toSeasonalNexusEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalNexusEstimateViews.toSeasonalNexusEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
