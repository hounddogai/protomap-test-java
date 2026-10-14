package com.acme.finance.leasing.renewal.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RenewalForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RenewalForecast item = RenewalForecasts.newRenewalForecast("code-42", "label-400");
        RenewalForecastView view = RenewalForecastViews.toRenewalForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RenewalForecastViews.toRenewalForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
