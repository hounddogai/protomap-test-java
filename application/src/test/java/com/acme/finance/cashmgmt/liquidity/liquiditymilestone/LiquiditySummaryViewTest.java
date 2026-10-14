package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LiquiditySummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LiquiditySummary item = LiquiditySummaries.newLiquiditySummary("code-721", "title-370");
        LiquiditySummaryView view = LiquiditySummaryViews.toLiquiditySummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LiquiditySummaryViews.toLiquiditySummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
