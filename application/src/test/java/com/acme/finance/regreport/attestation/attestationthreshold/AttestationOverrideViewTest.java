package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AttestationOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AttestationOverride item = AttestationOverrides.newAttestationOverride("code-138", "label-741");
        AttestationOverrideView view = AttestationOverrideViews.toAttestationOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AttestationOverrideViews.toAttestationOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
