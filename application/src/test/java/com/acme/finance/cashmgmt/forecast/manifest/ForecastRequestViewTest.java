package com.acme.finance.cashmgmt.forecast.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ForecastRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ForecastRequest item = ForecastRequests.newForecastRequest("code-179", "name-783");
        ForecastRequestView view = ForecastRequestViews.toForecastRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ForecastRequestViews.toForecastRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
