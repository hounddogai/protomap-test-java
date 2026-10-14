package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CovenantAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CovenantAssignment item = CovenantAssignments.newCovenantAssignment("code-538", "label-636");
        CovenantAssignmentView view = CovenantAssignmentViews.toCovenantAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CovenantAssignmentViews.toCovenantAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
