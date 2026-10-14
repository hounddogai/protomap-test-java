package com.acme.finance.cashmgmt.sweep.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SweepCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SweepCycle item = SweepCycles.newSweepCycle("code-363", "title-525");
        SweepCycleView view = SweepCycleViews.toSweepCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SweepCycleViews.toSweepCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
