package com.acme.finance.spendctl.spendlimit.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SpendLimitForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SpendLimitForecast item = SpendLimitForecasts.newSpendLimitForecast("code-20", "label-687");
        SpendLimitForecastView view = SpendLimitForecastViews.toSpendLimitForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SpendLimitForecastViews.toSpendLimitForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
