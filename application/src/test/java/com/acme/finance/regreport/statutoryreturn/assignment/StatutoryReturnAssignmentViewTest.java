package com.acme.finance.regreport.statutoryreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StatutoryReturnAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StatutoryReturnAssignment item = StatutoryReturnAssignments.newStatutoryReturnAssignment("code-524", "title-822");
        StatutoryReturnAssignmentView view = StatutoryReturnAssignmentViews.toStatutoryReturnAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StatutoryReturnAssignmentViews.toStatutoryReturnAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
