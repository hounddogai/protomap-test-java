package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PlanVersionTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PlanVersionTier item = PlanVersionTiers.newPlanVersionTier("code-148", "label-474");
        PlanVersionTierView view = PlanVersionTierViews.toPlanVersionTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PlanVersionTierViews.toPlanVersionTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
