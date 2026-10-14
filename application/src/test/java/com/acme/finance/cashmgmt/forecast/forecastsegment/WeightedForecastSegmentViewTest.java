package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedForecastSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedForecastSegment item = WeightedForecastSegments.newWeightedForecastSegment("code-497", "label-131");
        WeightedForecastSegmentView view = WeightedForecastSegmentViews.toWeightedForecastSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedForecastSegmentViews.toWeightedForecastSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
