package com.acme.finance.cashmgmt.liquidity.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LiquidityOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LiquidityOverride item = LiquidityOverrides.newLiquidityOverride("code-795", "title-979");
        LiquidityOverrideView view = LiquidityOverrideViews.toLiquidityOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LiquidityOverrideViews.toLiquidityOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
