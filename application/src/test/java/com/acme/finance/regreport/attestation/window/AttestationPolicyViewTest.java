package com.acme.finance.regreport.attestation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AttestationPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AttestationPolicy item = AttestationPolicies.newAttestationPolicy("code-516", "name-392");
        AttestationPolicyView view = AttestationPolicyViews.toAttestationPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AttestationPolicyViews.toAttestationPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
