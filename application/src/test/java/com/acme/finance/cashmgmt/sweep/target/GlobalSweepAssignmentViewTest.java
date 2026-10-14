package com.acme.finance.cashmgmt.sweep.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalSweepAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalSweepAssignment item = GlobalSweepAssignments.newGlobalSweepAssignment("code-203", "title-732");
        GlobalSweepAssignmentView view = GlobalSweepAssignmentViews.toGlobalSweepAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalSweepAssignmentViews.toGlobalSweepAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
