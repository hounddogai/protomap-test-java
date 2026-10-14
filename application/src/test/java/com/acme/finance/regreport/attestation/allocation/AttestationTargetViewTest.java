package com.acme.finance.regreport.attestation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AttestationTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AttestationTarget item = AttestationTargets.newAttestationTarget("code-212", "title-667");
        AttestationTargetView view = AttestationTargetViews.toAttestationTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AttestationTargetViews.toAttestationTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
