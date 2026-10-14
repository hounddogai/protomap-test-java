package com.acme.finance.investor.capitalcall.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingCapitalCallOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingCapitalCallOverride item = PendingCapitalCallOverrides.newPendingCapitalCallOverride("code-181", "label-211");
        PendingCapitalCallOverrideView view = PendingCapitalCallOverrideViews.toPendingCapitalCallOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingCapitalCallOverrideViews.toPendingCapitalCallOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
