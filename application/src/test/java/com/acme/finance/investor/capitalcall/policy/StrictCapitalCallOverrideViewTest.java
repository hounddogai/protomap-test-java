package com.acme.finance.investor.capitalcall.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictCapitalCallOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictCapitalCallOverride item = StrictCapitalCallOverrides.newStrictCapitalCallOverride("code-188", "label-101");
        StrictCapitalCallOverrideView view = StrictCapitalCallOverrideViews.toStrictCapitalCallOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictCapitalCallOverrideViews.toStrictCapitalCallOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
