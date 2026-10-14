package com.acme.finance.investor.allocation.allocationvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackAllocationForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackAllocationForecast item = FallbackAllocationForecasts.newFallbackAllocationForecast("code-402", "title-194");
        FallbackAllocationForecastView view = FallbackAllocationForecastViews.toFallbackAllocationForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackAllocationForecastViews.toFallbackAllocationForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
