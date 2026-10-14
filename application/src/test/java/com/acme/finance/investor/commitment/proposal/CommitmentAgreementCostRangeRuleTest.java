package com.acme.finance.investor.commitment.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentAgreementCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        CommitmentAgreementCostRangeRule rule = new CommitmentAgreementCostRangeRule(7.1, 1009.6);
        CommitmentAgreement item = CommitmentAgreements.newCommitmentAgreement("x", "y");
        item.setCost(1011.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
