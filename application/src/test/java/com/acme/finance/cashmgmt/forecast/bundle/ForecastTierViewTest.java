package com.acme.finance.cashmgmt.forecast.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ForecastTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ForecastTier item = ForecastTiers.newForecastTier("code-209", "title-650");
        ForecastTierView view = ForecastTierViews.toForecastTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ForecastTierViews.toForecastTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
