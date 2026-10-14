package com.acme.finance.taxops.provision.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ProvisionAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ProvisionAssignment item = ProvisionAssignments.newProvisionAssignment("code-908", "label-468");
        ProvisionAssignmentView view = ProvisionAssignmentViews.toProvisionAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ProvisionAssignmentViews.toProvisionAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
