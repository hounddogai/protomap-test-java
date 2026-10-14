package com.acme.finance.credit.creditline.lineplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CreditLineAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CreditLineAssignment item = CreditLineAssignments.newCreditLineAssignment("code-379", "title-611");
        CreditLineAssignmentView view = CreditLineAssignmentViews.toCreditLineAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CreditLineAssignmentViews.toCreditLineAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
