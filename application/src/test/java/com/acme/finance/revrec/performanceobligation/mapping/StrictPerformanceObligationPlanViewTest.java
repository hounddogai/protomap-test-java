package com.acme.finance.revrec.performanceobligation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictPerformanceObligationPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictPerformanceObligationPlan item = StrictPerformanceObligationPlans.newStrictPerformanceObligationPlan("code-563", "title-68");
        StrictPerformanceObligationPlanView view = StrictPerformanceObligationPlanViews.toStrictPerformanceObligationPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictPerformanceObligationPlanViews.toStrictPerformanceObligationPlanViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
