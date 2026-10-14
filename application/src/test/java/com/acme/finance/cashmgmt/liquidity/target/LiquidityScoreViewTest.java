package com.acme.finance.cashmgmt.liquidity.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LiquidityScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LiquidityScore item = LiquidityScores.newLiquidityScore("code-622", "name-356");
        LiquidityScoreView view = LiquidityScoreViews.toLiquidityScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LiquidityScoreViews.toLiquidityScoreViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
