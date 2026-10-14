package com.acme.finance.taxops.provision.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ProvisionForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ProvisionForecast item = ProvisionForecasts.newProvisionForecast("code-814", "title-113");
        ProvisionForecastView view = ProvisionForecastViews.toProvisionForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ProvisionForecastViews.toProvisionForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
