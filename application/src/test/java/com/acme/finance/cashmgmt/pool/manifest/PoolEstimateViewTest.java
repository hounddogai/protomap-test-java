package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PoolEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PoolEstimate item = PoolEstimates.newPoolEstimate("code-250", "label-543");
        PoolEstimateView view = PoolEstimateViews.toPoolEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PoolEstimateViews.toPoolEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
