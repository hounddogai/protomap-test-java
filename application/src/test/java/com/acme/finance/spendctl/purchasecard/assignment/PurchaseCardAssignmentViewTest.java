package com.acme.finance.spendctl.purchasecard.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PurchaseCardAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PurchaseCardAssignment item = PurchaseCardAssignments.newPurchaseCardAssignment("code-523", "title-727");
        PurchaseCardAssignmentView view = PurchaseCardAssignmentViews.toPurchaseCardAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PurchaseCardAssignmentViews.toPurchaseCardAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
