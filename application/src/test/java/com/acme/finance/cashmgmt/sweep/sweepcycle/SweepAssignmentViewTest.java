package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SweepAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SweepAssignment item = SweepAssignments.newSweepAssignment("code-462", "title-814");
        SweepAssignmentView view = SweepAssignmentViews.toSweepAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SweepAssignmentViews.toSweepAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
