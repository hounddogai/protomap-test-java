package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredSweepCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredSweepCycle item = TieredSweepCycles.newTieredSweepCycle("code-538", "name-750");
        TieredSweepCycleView view = TieredSweepCycleViews.toTieredSweepCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredSweepCycleViews.toTieredSweepCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
