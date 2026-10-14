package com.acme.finance.cashmgmt.liquidity.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingLiquidityVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingLiquidityVariance item = PendingLiquidityVariances.newPendingLiquidityVariance("code-817", "label-198");
        PendingLiquidityVarianceView view = PendingLiquidityVarianceViews.toPendingLiquidityVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingLiquidityVarianceViews.toPendingLiquidityVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
