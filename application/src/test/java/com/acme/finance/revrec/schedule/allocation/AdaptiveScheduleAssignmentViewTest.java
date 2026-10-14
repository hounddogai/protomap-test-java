package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveScheduleAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveScheduleAssignment item = AdaptiveScheduleAssignments.newAdaptiveScheduleAssignment("code-602", "title-931");
        AdaptiveScheduleAssignmentView view = AdaptiveScheduleAssignmentViews.toAdaptiveScheduleAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveScheduleAssignmentViews.toAdaptiveScheduleAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
