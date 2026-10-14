package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PolicyBreachAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PolicyBreachAdjustment item = PolicyBreachAdjustments.newPolicyBreachAdjustment("code-839", "name-20");
        PolicyBreachAdjustmentView view = PolicyBreachAdjustmentViews.toPolicyBreachAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PolicyBreachAdjustmentViews.toPolicyBreachAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
