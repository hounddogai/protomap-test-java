package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedForecastVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedForecastVariance item = WeightedForecastVariances.newWeightedForecastVariance("code-469", "label-903");
        WeightedForecastVarianceView view = WeightedForecastVarianceViews.toWeightedForecastVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedForecastVarianceViews.toWeightedForecastVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
