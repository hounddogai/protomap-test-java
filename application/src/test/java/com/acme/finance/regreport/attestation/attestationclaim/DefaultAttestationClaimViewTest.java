package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultAttestationClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultAttestationClaim item = DefaultAttestationClaims.newDefaultAttestationClaim("code-245", "title-137");
        DefaultAttestationClaimView view = DefaultAttestationClaimViews.toDefaultAttestationClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultAttestationClaimViews.toDefaultAttestationClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
