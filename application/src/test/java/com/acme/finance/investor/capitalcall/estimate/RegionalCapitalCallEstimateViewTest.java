package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalCapitalCallEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalCapitalCallEstimate item = RegionalCapitalCallEstimates.newRegionalCapitalCallEstimate("code-357", "title-758");
        RegionalCapitalCallEstimateView view = RegionalCapitalCallEstimateViews.toRegionalCapitalCallEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalCapitalCallEstimateViews.toRegionalCapitalCallEstimateViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
