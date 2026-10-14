package com.acme.finance.regreport.attestation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveAttestationPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveAttestationPolicy item = AdaptiveAttestationPolicies.newAdaptiveAttestationPolicy("code-489", "label-525");
        AdaptiveAttestationPolicyView view = AdaptiveAttestationPolicyViews.toAdaptiveAttestationPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveAttestationPolicyViews.toAdaptiveAttestationPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
