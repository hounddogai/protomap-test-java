package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AttestationBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AttestationBaseline item = AttestationBaselines.newAttestationBaseline("code-230", "name-705");
        AttestationBaselineView view = AttestationBaselineViews.toAttestationBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AttestationBaselineViews.toAttestationBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
