package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedPoolBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedPoolBaseline item = WeightedPoolBaselines.newWeightedPoolBaseline("code-89", "title-525");
        WeightedPoolBaselineView view = WeightedPoolBaselineViews.toWeightedPoolBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedPoolBaselineViews.toWeightedPoolBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
