package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationProposalGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        AttestationProposalGraceDaysRangeRule rule = new AttestationProposalGraceDaysRangeRule(64, 255);
        AttestationProposal item = AttestationProposals.newAttestationProposal("x", "y");
        item.setGraceDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
