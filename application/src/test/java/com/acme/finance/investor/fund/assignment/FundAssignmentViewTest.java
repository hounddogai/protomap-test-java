package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FundAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FundAssignment item = FundAssignments.newFundAssignment("code-442", "label-455");
        FundAssignmentView view = FundAssignmentViews.toFundAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FundAssignmentViews.toFundAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
