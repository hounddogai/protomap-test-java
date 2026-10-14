package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CapitalCallOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CapitalCallOverride item = CapitalCallOverrides.newCapitalCallOverride("code-837", "title-611");
        CapitalCallOverrideView view = CapitalCallOverrideViews.toCapitalCallOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CapitalCallOverrideViews.toCapitalCallOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
