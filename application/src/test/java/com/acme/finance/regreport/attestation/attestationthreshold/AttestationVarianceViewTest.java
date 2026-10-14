package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AttestationVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AttestationVariance item = AttestationVariances.newAttestationVariance("code-388", "name-224");
        AttestationVarianceView view = AttestationVarianceViews.toAttestationVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AttestationVarianceViews.toAttestationVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
