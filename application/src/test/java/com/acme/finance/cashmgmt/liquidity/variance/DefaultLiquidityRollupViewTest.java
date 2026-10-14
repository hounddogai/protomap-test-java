package com.acme.finance.cashmgmt.liquidity.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultLiquidityRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultLiquidityRollup item = DefaultLiquidityRollups.newDefaultLiquidityRollup("code-971", "title-998");
        DefaultLiquidityRollupView view = DefaultLiquidityRollupViews.toDefaultLiquidityRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultLiquidityRollupViews.toDefaultLiquidityRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
