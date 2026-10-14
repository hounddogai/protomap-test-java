package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PlanVersionBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PlanVersionBaseline item = PlanVersionBaselines.newPlanVersionBaseline("code-224", "label-309");
        PlanVersionBaselineView view = PlanVersionBaselineViews.toPlanVersionBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PlanVersionBaselineViews.toPlanVersionBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
