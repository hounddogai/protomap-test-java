package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredLiquidityScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredLiquidityScore item = TieredLiquidityScores.newTieredLiquidityScore("code-231", "title-516");
        TieredLiquidityScoreView view = TieredLiquidityScoreViews.toTieredLiquidityScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredLiquidityScoreViews.toTieredLiquidityScoreViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
