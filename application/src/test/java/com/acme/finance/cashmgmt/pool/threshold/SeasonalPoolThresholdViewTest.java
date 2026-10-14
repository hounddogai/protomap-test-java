package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalPoolThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalPoolThreshold item = SeasonalPoolThresholds.newSeasonalPoolThreshold("code-119", "name-495");
        SeasonalPoolThresholdView view = SeasonalPoolThresholdViews.toSeasonalPoolThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalPoolThresholdViews.toSeasonalPoolThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
