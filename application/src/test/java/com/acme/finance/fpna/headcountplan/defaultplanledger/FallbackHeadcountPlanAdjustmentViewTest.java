package com.acme.finance.fpna.headcountplan.defaultplanledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackHeadcountPlanAdjustment item = FallbackHeadcountPlanAdjustments.newFallbackHeadcountPlanAdjustment("code-893", "name-644");
        FallbackHeadcountPlanAdjustmentView view = FallbackHeadcountPlanAdjustmentViews.toFallbackHeadcountPlanAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackHeadcountPlanAdjustmentViews.toFallbackHeadcountPlanAdjustmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
