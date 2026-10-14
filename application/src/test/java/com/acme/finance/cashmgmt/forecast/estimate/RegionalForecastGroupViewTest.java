package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalForecastGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalForecastGroup item = RegionalForecastGroups.newRegionalForecastGroup("code-960", "title-77");
        RegionalForecastGroupView view = RegionalForecastGroupViews.toRegionalForecastGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalForecastGroupViews.toRegionalForecastGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
