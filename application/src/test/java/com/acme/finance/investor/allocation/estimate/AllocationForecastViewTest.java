package com.acme.finance.investor.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationForecast item = AllocationForecasts.newAllocationForecast("code-10", "name-238");
        AllocationForecastView view = AllocationForecastViews.toAllocationForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationForecastViews.toAllocationForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
