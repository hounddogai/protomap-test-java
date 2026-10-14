package com.acme.finance.taxops.withholding.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientWithholdingPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientWithholdingPlan item = LenientWithholdingPlans.newLenientWithholdingPlan("code-388", "name-339");
        LenientWithholdingPlanView view = LenientWithholdingPlanViews.toLenientWithholdingPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientWithholdingPlanViews.toLenientWithholdingPlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
