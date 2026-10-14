package com.acme.finance.spendctl.policybreach.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PolicyBreachAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PolicyBreachAllocation item = PolicyBreachAllocations.newPolicyBreachAllocation("code-54", "title-752");
        PolicyBreachAllocationView view = PolicyBreachAllocationViews.toPolicyBreachAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PolicyBreachAllocationViews.toPolicyBreachAllocationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
