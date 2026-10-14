package com.acme.finance.taxops.taxlot.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackTaxLotForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackTaxLotForecast item = FallbackTaxLotForecasts.newFallbackTaxLotForecast("code-316", "title-89");
        FallbackTaxLotForecastView view = FallbackTaxLotForecastViews.toFallbackTaxLotForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackTaxLotForecastViews.toFallbackTaxLotForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
