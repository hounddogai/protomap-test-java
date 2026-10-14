package com.acme.finance.credit.collateral.collateralcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualCollateralAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualCollateralAssignment item = ManualCollateralAssignments.newManualCollateralAssignment("code-501", "title-1");
        ManualCollateralAssignmentView view = ManualCollateralAssignmentViews.toManualCollateralAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualCollateralAssignmentViews.toManualCollateralAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
