package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PerformanceObligationPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PerformanceObligationPolicy item = PerformanceObligationPolicies.newPerformanceObligationPolicy("code-22", "name-537");
        PerformanceObligationPolicyView view = PerformanceObligationPolicyViews.toPerformanceObligationPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PerformanceObligationPolicyViews.toPerformanceObligationPolicyViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
