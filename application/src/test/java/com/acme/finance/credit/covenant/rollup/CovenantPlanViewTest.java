package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CovenantPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CovenantPlan item = CovenantPlans.newCovenantPlan("code-101", "name-308");
        CovenantPlanView view = CovenantPlanViews.toCovenantPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CovenantPlanViews.toCovenantPlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
