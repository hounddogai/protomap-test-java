package com.acme.finance.fpna.headcountplan.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class HeadcountPlanAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        HeadcountPlanAssignment item = HeadcountPlanAssignments.newHeadcountPlanAssignment("code-683", "name-377");
        HeadcountPlanAssignmentView view = HeadcountPlanAssignmentViews.toHeadcountPlanAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, HeadcountPlanAssignmentViews.toHeadcountPlanAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
