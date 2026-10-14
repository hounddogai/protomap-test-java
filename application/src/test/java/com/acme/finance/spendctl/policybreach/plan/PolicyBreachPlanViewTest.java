package com.acme.finance.spendctl.policybreach.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PolicyBreachPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PolicyBreachPlan item = PolicyBreachPlans.newPolicyBreachPlan("code-52", "name-76");
        PolicyBreachPlanView view = PolicyBreachPlanViews.toPolicyBreachPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PolicyBreachPlanViews.toPolicyBreachPlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
