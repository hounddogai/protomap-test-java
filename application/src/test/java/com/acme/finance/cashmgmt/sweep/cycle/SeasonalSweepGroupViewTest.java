package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalSweepGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalSweepGroup item = SeasonalSweepGroups.newSeasonalSweepGroup("code-613", "name-360");
        SeasonalSweepGroupView view = SeasonalSweepGroupViews.toSeasonalSweepGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalSweepGroupViews.toSeasonalSweepGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
