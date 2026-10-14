package com.acme.finance.cashmgmt.pool.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedPoolAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedPoolAssignment item = WeightedPoolAssignments.newWeightedPoolAssignment("code-326", "name-654");
        WeightedPoolAssignmentView view = WeightedPoolAssignmentViews.toWeightedPoolAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedPoolAssignmentViews.toWeightedPoolAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
