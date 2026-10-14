package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PolicyBreachTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PolicyBreachTarget item = PolicyBreachTargets.newPolicyBreachTarget("code-3", "name-282");
        PolicyBreachTargetView view = PolicyBreachTargetViews.toPolicyBreachTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PolicyBreachTargetViews.toPolicyBreachTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
