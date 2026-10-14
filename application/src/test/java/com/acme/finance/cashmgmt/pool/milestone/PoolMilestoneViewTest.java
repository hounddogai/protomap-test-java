package com.acme.finance.cashmgmt.pool.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PoolMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PoolMilestone item = PoolMilestones.newPoolMilestone("code-159", "name-757");
        PoolMilestoneView view = PoolMilestoneViews.toPoolMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PoolMilestoneViews.toPoolMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
