package com.acme.finance.cashmgmt.forecast.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ForecastSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ForecastSegment item = ForecastSegments.newForecastSegment("code-838", "label-634");
        ForecastSegmentView view = ForecastSegmentViews.toForecastSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ForecastSegmentViews.toForecastSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
