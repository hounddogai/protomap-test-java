package com.acme.finance.taxops.filing.filingforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalFilingEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalFilingEstimate item = SeasonalFilingEstimates.newSeasonalFilingEstimate("code-636", "title-843");
        SeasonalFilingEstimateView view = SeasonalFilingEstimateViews.toSeasonalFilingEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalFilingEstimateViews.toSeasonalFilingEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
