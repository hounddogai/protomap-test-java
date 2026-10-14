package com.acme.finance.credit.limitbreach.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LimitBreachAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LimitBreachAssignment item = LimitBreachAssignments.newLimitBreachAssignment("code-542", "name-568");
        LimitBreachAssignmentView view = LimitBreachAssignmentViews.toLimitBreachAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LimitBreachAssignmentViews.toLimitBreachAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
