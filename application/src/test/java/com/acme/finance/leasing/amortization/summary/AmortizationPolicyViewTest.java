package com.acme.finance.leasing.amortization.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AmortizationPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AmortizationPolicy item = AmortizationPolicies.newAmortizationPolicy("code-751", "name-284");
        AmortizationPolicyView view = AmortizationPolicyViews.toAmortizationPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AmortizationPolicyViews.toAmortizationPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
