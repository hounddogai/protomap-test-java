package com.acme.finance.taxops.taxreturn.returnpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedTaxReturnForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedTaxReturnForecast item = WeightedTaxReturnForecasts.newWeightedTaxReturnForecast("code-99", "label-268");
        WeightedTaxReturnForecastView view = WeightedTaxReturnForecastViews.toWeightedTaxReturnForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedTaxReturnForecastViews.toWeightedTaxReturnForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
