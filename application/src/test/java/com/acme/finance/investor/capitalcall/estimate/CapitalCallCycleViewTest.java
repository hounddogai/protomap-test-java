package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CapitalCallCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CapitalCallCycle item = CapitalCallCycles.newCapitalCallCycle("code-592", "name-840");
        CapitalCallCycleView view = CapitalCallCycleViews.toCapitalCallCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CapitalCallCycleViews.toCapitalCallCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
