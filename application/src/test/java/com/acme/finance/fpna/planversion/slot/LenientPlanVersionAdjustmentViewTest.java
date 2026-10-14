package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientPlanVersionAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientPlanVersionAdjustment item = LenientPlanVersionAdjustments.newLenientPlanVersionAdjustment("code-616", "name-141");
        LenientPlanVersionAdjustmentView view = LenientPlanVersionAdjustmentViews.toLenientPlanVersionAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientPlanVersionAdjustmentViews.toLenientPlanVersionAdjustmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
