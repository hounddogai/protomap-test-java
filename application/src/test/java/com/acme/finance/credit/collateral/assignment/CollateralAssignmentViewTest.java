package com.acme.finance.credit.collateral.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CollateralAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CollateralAssignment item = CollateralAssignments.newCollateralAssignment("code-736", "label-192");
        CollateralAssignmentView view = CollateralAssignmentViews.toCollateralAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CollateralAssignmentViews.toCollateralAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
