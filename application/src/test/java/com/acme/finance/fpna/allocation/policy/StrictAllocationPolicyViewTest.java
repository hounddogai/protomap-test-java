package com.acme.finance.fpna.allocation.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictAllocationPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictAllocationPolicy item = StrictAllocationPolicies.newStrictAllocationPolicy("code-900", "name-967");
        StrictAllocationPolicyView view = StrictAllocationPolicyViews.toStrictAllocationPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictAllocationPolicyViews.toStrictAllocationPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
