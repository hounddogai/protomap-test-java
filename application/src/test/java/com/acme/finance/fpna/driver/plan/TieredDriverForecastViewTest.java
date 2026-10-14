package com.acme.finance.fpna.driver.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredDriverForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredDriverForecast item = TieredDriverForecasts.newTieredDriverForecast("code-923", "name-419");
        TieredDriverForecastView view = TieredDriverForecastViews.toTieredDriverForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredDriverForecastViews.toTieredDriverForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
