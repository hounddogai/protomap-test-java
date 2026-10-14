package com.acme.finance.taxops.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalFilingForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalFilingForecast item = GlobalFilingForecasts.newGlobalFilingForecast("code-828", "title-420");
        GlobalFilingForecastView view = GlobalFilingForecastViews.toGlobalFilingForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalFilingForecastViews.toGlobalFilingForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
