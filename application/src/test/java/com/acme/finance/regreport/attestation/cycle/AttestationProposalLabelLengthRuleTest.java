package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationProposalLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AttestationProposalLabelLengthRule rule = new AttestationProposalLabelLengthRule(1000);
        AttestationProposal item = AttestationProposals.newAttestationProposal("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
