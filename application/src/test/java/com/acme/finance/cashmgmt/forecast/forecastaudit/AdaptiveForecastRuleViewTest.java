package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveForecastRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveForecastRule item = AdaptiveForecastRules.newAdaptiveForecastRule("code-569", "name-798");
        AdaptiveForecastRuleView view = AdaptiveForecastRuleViews.toAdaptiveForecastRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveForecastRuleViews.toAdaptiveForecastRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
