package com.acme.finance.cashmgmt.forecast.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ForecastEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ForecastEstimate item = ForecastEstimates.newForecastEstimate("code-921", "title-534");
        ForecastEstimateView view = ForecastEstimateViews.toForecastEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ForecastEstimateViews.toForecastEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
