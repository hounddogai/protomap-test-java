package com.acme.finance.cashmgmt.liquidity.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LiquiditySegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LiquiditySegment item = LiquiditySegments.newLiquiditySegment("code-582", "name-38");
        LiquiditySegmentView view = LiquiditySegmentViews.toLiquiditySegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LiquiditySegmentViews.toLiquiditySegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
