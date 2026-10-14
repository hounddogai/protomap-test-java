package com.acme.finance.investor.commitment.commitmentsnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictCommitmentProposalMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        StrictCommitmentProposalMaximumRangeRule rule = new StrictCommitmentProposalMaximumRangeRule(7.1, 1798.9);
        StrictCommitmentProposal item = StrictCommitmentProposals.newStrictCommitmentProposal("x", "y");
        item.setMaximum(1800.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
