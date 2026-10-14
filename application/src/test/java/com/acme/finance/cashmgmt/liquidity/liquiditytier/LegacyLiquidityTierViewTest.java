package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyLiquidityTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyLiquidityTier item = LegacyLiquidityTiers.newLegacyLiquidityTier("code-223", "name-158");
        LegacyLiquidityTierView view = LegacyLiquidityTierViews.toLegacyLiquidityTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyLiquidityTierViews.toLegacyLiquidityTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
