package com.acme.finance.taxops.provision.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingProvisionAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingProvisionAssignment item = RollingProvisionAssignments.newRollingProvisionAssignment("code-586", "title-189");
        RollingProvisionAssignmentView view = RollingProvisionAssignmentViews.toRollingProvisionAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingProvisionAssignmentViews.toRollingProvisionAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
