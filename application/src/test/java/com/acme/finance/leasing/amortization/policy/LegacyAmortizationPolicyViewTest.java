package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyAmortizationPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyAmortizationPolicy item = LegacyAmortizationPolicies.newLegacyAmortizationPolicy("code-236", "label-244");
        LegacyAmortizationPolicyView view = LegacyAmortizationPolicyViews.toLegacyAmortizationPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyAmortizationPolicyViews.toLegacyAmortizationPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
