package com.acme.finance.cashmgmt.liquidity.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingLiquidityEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingLiquidityEntry item = RollingLiquidityEntries.newRollingLiquidityEntry("code-344", "title-110");
        RollingLiquidityEntryView view = RollingLiquidityEntryViews.toRollingLiquidityEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingLiquidityEntryViews.toRollingLiquidityEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
