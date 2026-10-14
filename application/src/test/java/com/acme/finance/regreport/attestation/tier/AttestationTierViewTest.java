package com.acme.finance.regreport.attestation.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AttestationTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AttestationTier item = AttestationTiers.newAttestationTier("code-434", "title-304");
        AttestationTierView view = AttestationTierViews.toAttestationTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AttestationTierViews.toAttestationTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
