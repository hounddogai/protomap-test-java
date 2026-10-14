package com.acme.finance.investor.capitalcall.calltier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedCapitalCallTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedCapitalCallTier item = CappedCapitalCallTiers.newCappedCapitalCallTier("code-189", "name-527");
        CappedCapitalCallTierView view = CappedCapitalCallTierViews.toCappedCapitalCallTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedCapitalCallTierViews.toCappedCapitalCallTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
