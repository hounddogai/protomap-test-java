package com.acme.finance.cashmgmt.liquidity.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LiquidityCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LiquidityCheckpoint item = LiquidityCheckpoints.newLiquidityCheckpoint("code-757", "label-96");
        LiquidityCheckpointView view = LiquidityCheckpointViews.toLiquidityCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LiquidityCheckpointViews.toLiquidityCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
