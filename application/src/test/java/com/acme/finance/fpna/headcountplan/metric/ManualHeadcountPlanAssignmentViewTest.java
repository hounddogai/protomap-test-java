package com.acme.finance.fpna.headcountplan.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualHeadcountPlanAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualHeadcountPlanAssignment item = ManualHeadcountPlanAssignments.newManualHeadcountPlanAssignment("code-273", "label-772");
        ManualHeadcountPlanAssignmentView view = ManualHeadcountPlanAssignmentViews.toManualHeadcountPlanAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualHeadcountPlanAssignmentViews.toManualHeadcountPlanAssignmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
