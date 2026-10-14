package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AttestationBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AttestationBundle item = AttestationBundles.newAttestationBundle("code-742", "title-380");
        AttestationBundleView view = AttestationBundleViews.toAttestationBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AttestationBundleViews.toAttestationBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
