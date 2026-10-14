package com.acme.finance.cashmgmt.liquidity.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LiquidityAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LiquidityAllocation item = LiquidityAllocations.newLiquidityAllocation("code-955", "name-822");
        LiquidityAllocationView view = LiquidityAllocationViews.toLiquidityAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LiquidityAllocationViews.toLiquidityAllocationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
