package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalAccrualAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalAccrualAssignment item = GlobalAccrualAssignments.newGlobalAccrualAssignment("code-18", "title-737");
        GlobalAccrualAssignmentView view = GlobalAccrualAssignmentViews.toGlobalAccrualAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalAccrualAssignmentViews.toGlobalAccrualAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
