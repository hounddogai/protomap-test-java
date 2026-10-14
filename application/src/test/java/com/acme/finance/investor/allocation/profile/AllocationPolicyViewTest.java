package com.acme.finance.investor.allocation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationPolicy item = AllocationPolicies.newAllocationPolicy("code-157", "label-547");
        AllocationPolicyView view = AllocationPolicyViews.toAllocationPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationPolicyViews.toAllocationPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
