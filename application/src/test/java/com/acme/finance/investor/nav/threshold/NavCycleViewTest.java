package com.acme.finance.investor.nav.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NavCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NavCycle item = NavCycles.newNavCycle("code-922", "name-924");
        NavCycleView view = NavCycleViews.toNavCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NavCycleViews.toNavCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
