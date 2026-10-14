package com.acme.finance.investor.nav.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NavBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NavBaseline item = NavBaselines.newNavBaseline("code-277", "label-903");
        NavBaselineView view = NavBaselineViews.toNavBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NavBaselineViews.toNavBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
