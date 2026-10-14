package com.acme.finance.regreport.attestation.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AttestationRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AttestationRequest item = AttestationRequests.newAttestationRequest("code-320", "title-861");
        AttestationRequestView view = AttestationRequestViews.toAttestationRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AttestationRequestViews.toAttestationRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
