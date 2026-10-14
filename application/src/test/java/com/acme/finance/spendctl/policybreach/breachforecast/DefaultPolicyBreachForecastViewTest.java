package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultPolicyBreachForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultPolicyBreachForecast item = DefaultPolicyBreachForecasts.newDefaultPolicyBreachForecast("code-251", "name-2");
        DefaultPolicyBreachForecastView view = DefaultPolicyBreachForecastViews.toDefaultPolicyBreachForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultPolicyBreachForecastViews.toDefaultPolicyBreachForecastViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
