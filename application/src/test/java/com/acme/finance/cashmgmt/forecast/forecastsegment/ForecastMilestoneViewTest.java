package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ForecastMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ForecastMilestone item = ForecastMilestones.newForecastMilestone("code-544", "title-370");
        ForecastMilestoneView view = ForecastMilestoneViews.toForecastMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ForecastMilestoneViews.toForecastMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
