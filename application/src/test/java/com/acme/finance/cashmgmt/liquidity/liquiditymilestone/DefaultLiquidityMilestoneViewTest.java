package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultLiquidityMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultLiquidityMilestone item = DefaultLiquidityMilestones.newDefaultLiquidityMilestone("code-988", "name-415");
        DefaultLiquidityMilestoneView view = DefaultLiquidityMilestoneViews.toDefaultLiquidityMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultLiquidityMilestoneViews.toDefaultLiquidityMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
