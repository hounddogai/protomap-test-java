package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class EliminationAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        EliminationAssignment item = EliminationAssignments.newEliminationAssignment("code-870", "title-472");
        EliminationAssignmentView view = EliminationAssignmentViews.toEliminationAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, EliminationAssignmentViews.toEliminationAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
