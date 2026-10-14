package com.acme.finance.cashmgmt.pool.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PoolBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PoolBaseline item = PoolBaselines.newPoolBaseline("code-273", "label-474");
        PoolBaselineView view = PoolBaselineViews.toPoolBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PoolBaselineViews.toPoolBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
