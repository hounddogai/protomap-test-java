package com.acme.finance.cashmgmt.liquidity.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LiquidityTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LiquidityTier item = LiquidityTiers.newLiquidityTier("code-661", "label-717");
        LiquidityTierView view = LiquidityTierViews.toLiquidityTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LiquidityTierViews.toLiquidityTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
