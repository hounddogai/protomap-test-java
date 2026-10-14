package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictSweepCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictSweepCycle item = StrictSweepCycles.newStrictSweepCycle("code-967", "title-871");
        StrictSweepCycleView view = StrictSweepCycleViews.toStrictSweepCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictSweepCycleViews.toStrictSweepCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
