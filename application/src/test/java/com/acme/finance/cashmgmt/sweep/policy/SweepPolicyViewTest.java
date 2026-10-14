package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SweepPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SweepPolicy item = SweepPolicies.newSweepPolicy("code-438", "label-944");
        SweepPolicyView view = SweepPolicyViews.toSweepPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SweepPolicyViews.toSweepPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
