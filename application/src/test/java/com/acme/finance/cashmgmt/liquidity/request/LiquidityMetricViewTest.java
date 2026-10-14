package com.acme.finance.cashmgmt.liquidity.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LiquidityMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LiquidityMetric item = LiquidityMetrics.newLiquidityMetric("code-519", "name-214");
        LiquidityMetricView view = LiquidityMetricViews.toLiquidityMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LiquidityMetricViews.toLiquidityMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
