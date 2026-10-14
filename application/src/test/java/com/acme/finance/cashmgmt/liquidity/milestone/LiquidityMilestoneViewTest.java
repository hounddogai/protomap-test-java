package com.acme.finance.cashmgmt.liquidity.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LiquidityMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LiquidityMilestone item = LiquidityMilestones.newLiquidityMilestone("code-487", "title-689");
        LiquidityMilestoneView view = LiquidityMilestoneViews.toLiquidityMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LiquidityMilestoneViews.toLiquidityMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
