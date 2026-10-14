package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredCreditLineAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredCreditLineAssignment item = TieredCreditLineAssignments.newTieredCreditLineAssignment("code-944", "name-396");
        TieredCreditLineAssignmentView view = TieredCreditLineAssignmentViews.toTieredCreditLineAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredCreditLineAssignmentViews.toTieredCreditLineAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
