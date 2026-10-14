package com.acme.finance.investor.capitalcall.callcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalCapitalCallCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalCapitalCallCycle item = RegionalCapitalCallCycles.newRegionalCapitalCallCycle("code-332", "name-87");
        RegionalCapitalCallCycleView view = RegionalCapitalCallCycleViews.toRegionalCapitalCallCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalCapitalCallCycleViews.toRegionalCapitalCallCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
