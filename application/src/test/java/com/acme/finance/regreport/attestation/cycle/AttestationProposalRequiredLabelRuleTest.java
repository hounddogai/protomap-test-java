package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationProposalRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AttestationProposalRequiredLabelRule rule = new AttestationProposalRequiredLabelRule("attestation proposal needs this field");
        AttestationProposal item = AttestationProposals.newAttestationProposal("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
