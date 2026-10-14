package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LiquidityEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LiquidityEntry item = LiquidityEntries.newLiquidityEntry("code-888", "title-526");
        LiquidityEntryView view = LiquidityEntryViews.toLiquidityEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LiquidityEntryViews.toLiquidityEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
