package com.acme.finance.leasing.renewal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualRenewalForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualRenewalForecast item = ManualRenewalForecasts.newManualRenewalForecast("code-106", "name-526");
        ManualRenewalForecastView view = ManualRenewalForecastViews.toManualRenewalForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualRenewalForecastViews.toManualRenewalForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
