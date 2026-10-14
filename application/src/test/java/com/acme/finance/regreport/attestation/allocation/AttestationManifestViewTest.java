package com.acme.finance.regreport.attestation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AttestationManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AttestationManifest item = AttestationManifests.newAttestationManifest("code-721", "label-798");
        AttestationManifestView view = AttestationManifestViews.toAttestationManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AttestationManifestViews.toAttestationManifestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
