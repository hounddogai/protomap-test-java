package com.acme.finance.fpna.headcountplan.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class HeadcountPlanAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        HeadcountPlanAdjustment item = HeadcountPlanAdjustments.newHeadcountPlanAdjustment("code-141", "title-718");
        HeadcountPlanAdjustmentView view = HeadcountPlanAdjustmentViews.toHeadcountPlanAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, HeadcountPlanAdjustmentViews.toHeadcountPlanAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
