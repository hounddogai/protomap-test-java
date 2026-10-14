package com.acme.finance.investor.distribution.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalDistributionEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalDistributionEstimate item = SeasonalDistributionEstimates.newSeasonalDistributionEstimate("code-494", "title-55");
        SeasonalDistributionEstimateView view = SeasonalDistributionEstimateViews.toSeasonalDistributionEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalDistributionEstimateViews.toSeasonalDistributionEstimateViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
