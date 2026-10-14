package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveSweepPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveSweepPolicy item = AdaptiveSweepPolicies.newAdaptiveSweepPolicy("code-791", "label-516");
        AdaptiveSweepPolicyView view = AdaptiveSweepPolicyViews.toAdaptiveSweepPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveSweepPolicyViews.toAdaptiveSweepPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
