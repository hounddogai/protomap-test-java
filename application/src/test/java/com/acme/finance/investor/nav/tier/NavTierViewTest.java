package com.acme.finance.investor.nav.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NavTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NavTier item = NavTiers.newNavTier("code-780", "label-309");
        NavTierView view = NavTierViews.toNavTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NavTierViews.toNavTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
