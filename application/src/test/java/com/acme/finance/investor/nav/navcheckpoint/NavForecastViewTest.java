package com.acme.finance.investor.nav.navcheckpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NavForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NavForecast item = NavForecasts.newNavForecast("code-834", "label-435");
        NavForecastView view = NavForecastViews.toNavForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NavForecastViews.toNavForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
