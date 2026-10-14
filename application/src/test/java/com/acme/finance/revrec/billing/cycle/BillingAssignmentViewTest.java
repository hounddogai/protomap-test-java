package com.acme.finance.revrec.billing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BillingAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BillingAssignment item = BillingAssignments.newBillingAssignment("code-737", "title-670");
        BillingAssignmentView view = BillingAssignmentViews.toBillingAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BillingAssignmentViews.toBillingAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
