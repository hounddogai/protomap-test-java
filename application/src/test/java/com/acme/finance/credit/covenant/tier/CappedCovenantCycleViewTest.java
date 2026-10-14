package com.acme.finance.credit.covenant.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedCovenantCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedCovenantCycle item = CappedCovenantCycles.newCappedCovenantCycle("code-398", "title-238");
        CappedCovenantCycleView view = CappedCovenantCycleViews.toCappedCovenantCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedCovenantCycleViews.toCappedCovenantCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
