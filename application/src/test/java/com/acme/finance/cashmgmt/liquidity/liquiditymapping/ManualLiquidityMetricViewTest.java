package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualLiquidityMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualLiquidityMetric item = ManualLiquidityMetrics.newManualLiquidityMetric("code-105", "name-1");
        ManualLiquidityMetricView view = ManualLiquidityMetricViews.toManualLiquidityMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualLiquidityMetricViews.toManualLiquidityMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
