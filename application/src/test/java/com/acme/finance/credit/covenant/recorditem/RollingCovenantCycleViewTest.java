package com.acme.finance.credit.covenant.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingCovenantCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingCovenantCycle item = RollingCovenantCycles.newRollingCovenantCycle("code-643", "name-648");
        RollingCovenantCycleView view = RollingCovenantCycleViews.toRollingCovenantCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingCovenantCycleViews.toRollingCovenantCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
