package com.acme.finance.investor.allocation.allocationitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingAllocationForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingAllocationForecast item = PendingAllocationForecasts.newPendingAllocationForecast("code-240", "label-922");
        PendingAllocationForecastView view = PendingAllocationForecastViews.toPendingAllocationForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingAllocationForecastViews.toPendingAllocationForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
