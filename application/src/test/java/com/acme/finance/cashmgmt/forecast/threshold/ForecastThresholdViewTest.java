package com.acme.finance.cashmgmt.forecast.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ForecastThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ForecastThreshold item = ForecastThresholds.newForecastThreshold("code-204", "label-530");
        ForecastThresholdView view = ForecastThresholdViews.toForecastThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ForecastThresholdViews.toForecastThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
