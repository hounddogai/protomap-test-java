package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AttestationProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AttestationProposal item = AttestationProposals.newAttestationProposal("code-148", "label-739");
        AttestationProposalView view = AttestationProposalViews.toAttestationProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AttestationProposalViews.toAttestationProposalViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
