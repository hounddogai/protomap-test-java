package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LiquiditySnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LiquiditySnapshot item = LiquiditySnapshots.newLiquiditySnapshot("code-936", "label-697");
        LiquiditySnapshotView view = LiquiditySnapshotViews.toLiquiditySnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LiquiditySnapshotViews.toLiquiditySnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
