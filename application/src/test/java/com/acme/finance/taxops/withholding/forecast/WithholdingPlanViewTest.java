package com.acme.finance.taxops.withholding.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WithholdingPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WithholdingPlan item = WithholdingPlans.newWithholdingPlan("code-427", "name-463");
        WithholdingPlanView view = WithholdingPlanViews.toWithholdingPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WithholdingPlanViews.toWithholdingPlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
