package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimarySweepPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimarySweepPolicy item = PrimarySweepPolicies.newPrimarySweepPolicy("code-998", "label-543");
        PrimarySweepPolicyView view = PrimarySweepPolicyViews.toPrimarySweepPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimarySweepPolicyViews.toPrimarySweepPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
