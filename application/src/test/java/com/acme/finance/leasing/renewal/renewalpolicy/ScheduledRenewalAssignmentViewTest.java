package com.acme.finance.leasing.renewal.renewalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledRenewalAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledRenewalAssignment item = ScheduledRenewalAssignments.newScheduledRenewalAssignment("code-419", "name-544");
        ScheduledRenewalAssignmentView view = ScheduledRenewalAssignmentViews.toScheduledRenewalAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledRenewalAssignmentViews.toScheduledRenewalAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
