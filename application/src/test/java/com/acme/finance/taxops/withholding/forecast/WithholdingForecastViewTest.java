package com.acme.finance.taxops.withholding.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WithholdingForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WithholdingForecast item = WithholdingForecasts.newWithholdingForecast("code-43", "title-426");
        WithholdingForecastView view = WithholdingForecastViews.toWithholdingForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WithholdingForecastViews.toWithholdingForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
