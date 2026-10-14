package com.acme.finance.revrec.schedule.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduleAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduleAssignment item = ScheduleAssignments.newScheduleAssignment("code-200", "label-275");
        ScheduleAssignmentView view = ScheduleAssignmentViews.toScheduleAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduleAssignmentViews.toScheduleAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
