package com.acme.finance.revrec.deferral.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualDeferralForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualDeferralForecast item = ManualDeferralForecasts.newManualDeferralForecast("code-202", "label-597");
        ManualDeferralForecastView view = ManualDeferralForecastViews.toManualDeferralForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualDeferralForecastViews.toManualDeferralForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
