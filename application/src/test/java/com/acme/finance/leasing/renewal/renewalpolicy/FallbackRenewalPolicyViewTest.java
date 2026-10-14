package com.acme.finance.leasing.renewal.renewalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackRenewalPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackRenewalPolicy item = FallbackRenewalPolicies.newFallbackRenewalPolicy("code-526", "label-572");
        FallbackRenewalPolicyView view = FallbackRenewalPolicyViews.toFallbackRenewalPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackRenewalPolicyViews.toFallbackRenewalPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
