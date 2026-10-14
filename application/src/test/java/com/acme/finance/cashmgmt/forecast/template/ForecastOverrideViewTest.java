package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ForecastOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ForecastOverride item = ForecastOverrides.newForecastOverride("code-978", "name-955");
        ForecastOverrideView view = ForecastOverrideViews.toForecastOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ForecastOverrideViews.toForecastOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
