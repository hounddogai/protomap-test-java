package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationProposalCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        AttestationProposalCategoryLengthRule rule = new AttestationProposalCategoryLengthRule(3600);
        AttestationProposal item = AttestationProposals.newAttestationProposal("x", "y");
        item.setCategory("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
