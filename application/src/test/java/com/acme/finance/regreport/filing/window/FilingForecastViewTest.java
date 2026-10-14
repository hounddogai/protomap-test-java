package com.acme.finance.regreport.filing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingForecast item = FilingForecasts.newFilingForecast("code-124", "title-971");
        FilingForecastView view = FilingForecastViews.toFilingForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingForecastViews.toFilingForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
