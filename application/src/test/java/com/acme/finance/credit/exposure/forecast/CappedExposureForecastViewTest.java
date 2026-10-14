package com.acme.finance.credit.exposure.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedExposureForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedExposureForecast item = CappedExposureForecasts.newCappedExposureForecast("code-694", "label-861");
        CappedExposureForecastView view = CappedExposureForecastViews.toCappedExposureForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedExposureForecastViews.toCappedExposureForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
