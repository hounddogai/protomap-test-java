package com.acme.finance.fpna.planversion.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PlanVersionVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PlanVersionVariance item = PlanVersionVariances.newPlanVersionVariance("code-459", "title-129");
        PlanVersionVarianceView view = PlanVersionVarianceViews.toPlanVersionVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PlanVersionVarianceViews.toPlanVersionVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
