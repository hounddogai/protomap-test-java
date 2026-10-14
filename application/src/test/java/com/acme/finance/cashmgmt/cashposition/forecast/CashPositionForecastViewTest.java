package com.acme.finance.cashmgmt.cashposition.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CashPositionForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CashPositionForecast item = CashPositionForecasts.newCashPositionForecast("code-517", "title-667");
        CashPositionForecastView view = CashPositionForecastViews.toCashPositionForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CashPositionForecastViews.toCashPositionForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
