package com.acme.finance.cashmgmt.liquidity.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledLiquidityRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledLiquidityRollup item = ScheduledLiquidityRollups.newScheduledLiquidityRollup("code-870", "label-364");
        ScheduledLiquidityRollupView view = ScheduledLiquidityRollupViews.toScheduledLiquidityRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledLiquidityRollupViews.toScheduledLiquidityRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
