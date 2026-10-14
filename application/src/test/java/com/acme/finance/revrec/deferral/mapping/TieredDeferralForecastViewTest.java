package com.acme.finance.revrec.deferral.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredDeferralForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredDeferralForecast item = TieredDeferralForecasts.newTieredDeferralForecast("code-979", "name-640");
        TieredDeferralForecastView view = TieredDeferralForecastViews.toTieredDeferralForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredDeferralForecastViews.toTieredDeferralForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
