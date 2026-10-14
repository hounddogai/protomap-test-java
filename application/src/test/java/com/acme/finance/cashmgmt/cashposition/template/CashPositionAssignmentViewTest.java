package com.acme.finance.cashmgmt.cashposition.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CashPositionAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CashPositionAssignment item = CashPositionAssignments.newCashPositionAssignment("code-158", "label-912");
        CashPositionAssignmentView view = CashPositionAssignmentViews.toCashPositionAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CashPositionAssignmentViews.toCashPositionAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
