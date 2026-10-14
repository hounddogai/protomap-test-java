package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientPolicyBreachForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientPolicyBreachForecast item = LenientPolicyBreachForecasts.newLenientPolicyBreachForecast("code-894", "label-864");
        LenientPolicyBreachForecastView view = LenientPolicyBreachForecastViews.toLenientPolicyBreachForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientPolicyBreachForecastViews.toLenientPolicyBreachForecastViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
