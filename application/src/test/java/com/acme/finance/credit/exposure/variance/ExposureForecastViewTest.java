package com.acme.finance.credit.exposure.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ExposureForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ExposureForecast item = ExposureForecasts.newExposureForecast("code-15", "name-209");
        ExposureForecastView view = ExposureForecastViews.toExposureForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ExposureForecastViews.toExposureForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
