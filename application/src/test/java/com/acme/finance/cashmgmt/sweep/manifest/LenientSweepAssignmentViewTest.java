package com.acme.finance.cashmgmt.sweep.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientSweepAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientSweepAssignment item = LenientSweepAssignments.newLenientSweepAssignment("code-223", "title-30");
        LenientSweepAssignmentView view = LenientSweepAssignmentViews.toLenientSweepAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientSweepAssignmentViews.toLenientSweepAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
