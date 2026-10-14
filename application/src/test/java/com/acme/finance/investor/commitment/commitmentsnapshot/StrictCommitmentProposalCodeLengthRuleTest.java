package com.acme.finance.investor.commitment.commitmentsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictCommitmentProposalCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StrictCommitmentProposalCodeLengthRule rule = new StrictCommitmentProposalCodeLengthRule(1000);
        StrictCommitmentProposal item = StrictCommitmentProposals.newStrictCommitmentProposal("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
