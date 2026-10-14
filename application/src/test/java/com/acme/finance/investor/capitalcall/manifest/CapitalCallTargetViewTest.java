package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CapitalCallTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CapitalCallTarget item = CapitalCallTargets.newCapitalCallTarget("code-348", "name-545");
        CapitalCallTargetView view = CapitalCallTargetViews.toCapitalCallTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CapitalCallTargetViews.toCapitalCallTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
