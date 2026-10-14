package com.acme.finance.fpna.planversion.versionallocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PlanVersionEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PlanVersionEstimate item = PlanVersionEstimates.newPlanVersionEstimate("code-154", "label-465");
        PlanVersionEstimateView view = PlanVersionEstimateViews.toPlanVersionEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PlanVersionEstimateViews.toPlanVersionEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
