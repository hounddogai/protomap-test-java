package com.acme.finance.cashmgmt.sweep.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalSweepThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalSweepThreshold item = SeasonalSweepThresholds.newSeasonalSweepThreshold("code-437", "title-849");
        SeasonalSweepThresholdView view = SeasonalSweepThresholdViews.toSeasonalSweepThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalSweepThresholdViews.toSeasonalSweepThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
