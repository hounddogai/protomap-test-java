package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultForecastTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultForecastTier item = DefaultForecastTiers.newDefaultForecastTier("code-615", "label-757");
        DefaultForecastTierView view = DefaultForecastTierViews.toDefaultForecastTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultForecastTierViews.toDefaultForecastTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
