package com.acme.finance.cashmgmt.pool.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalPoolTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalPoolTier item = GlobalPoolTiers.newGlobalPoolTier("code-337", "label-418");
        GlobalPoolTierView view = GlobalPoolTierViews.toGlobalPoolTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalPoolTierViews.toGlobalPoolTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
