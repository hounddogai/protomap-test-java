package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AttestationAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AttestationAdjustment item = AttestationAdjustments.newAttestationAdjustment("code-861", "label-448");
        AttestationAdjustmentView view = AttestationAdjustmentViews.toAttestationAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AttestationAdjustmentViews.toAttestationAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
