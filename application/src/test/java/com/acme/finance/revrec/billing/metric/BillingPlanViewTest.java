package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BillingPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BillingPlan item = BillingPlans.newBillingPlan("code-531", "label-189");
        BillingPlanView view = BillingPlanViews.toBillingPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BillingPlanViews.toBillingPlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
