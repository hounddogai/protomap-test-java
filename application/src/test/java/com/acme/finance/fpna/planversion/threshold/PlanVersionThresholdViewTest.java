package com.acme.finance.fpna.planversion.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PlanVersionThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PlanVersionThreshold item = PlanVersionThresholds.newPlanVersionThreshold("code-309", "name-295");
        PlanVersionThresholdView view = PlanVersionThresholdViews.toPlanVersionThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PlanVersionThresholdViews.toPlanVersionThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
