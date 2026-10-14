package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LiquidityMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LiquidityMapping item = LiquidityMappings.newLiquidityMapping("code-543", "title-370");
        LiquidityMappingView view = LiquidityMappingViews.toLiquidityMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LiquidityMappingViews.toLiquidityMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
