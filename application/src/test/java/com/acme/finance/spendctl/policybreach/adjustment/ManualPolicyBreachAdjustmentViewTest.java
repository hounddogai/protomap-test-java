package com.acme.finance.spendctl.policybreach.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualPolicyBreachAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualPolicyBreachAdjustment item = ManualPolicyBreachAdjustments.newManualPolicyBreachAdjustment("code-885", "label-82");
        ManualPolicyBreachAdjustmentView view = ManualPolicyBreachAdjustmentViews.toManualPolicyBreachAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualPolicyBreachAdjustmentViews.toManualPolicyBreachAdjustmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
