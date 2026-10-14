package com.acme.finance.fpna.headcountplan.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultHeadcountPlanAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultHeadcountPlanAssignment item = DefaultHeadcountPlanAssignments.newDefaultHeadcountPlanAssignment("code-548", "title-932");
        DefaultHeadcountPlanAssignmentView view = DefaultHeadcountPlanAssignmentViews.toDefaultHeadcountPlanAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultHeadcountPlanAssignmentViews.toDefaultHeadcountPlanAssignmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
