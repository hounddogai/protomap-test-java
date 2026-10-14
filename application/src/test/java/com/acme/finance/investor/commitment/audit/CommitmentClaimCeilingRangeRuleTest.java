package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentClaimCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        CommitmentClaimCeilingRangeRule rule = new CommitmentClaimCeilingRangeRule(8.8, 4501.0);
        CommitmentClaim item = CommitmentClaims.newCommitmentClaim("x", "y");
        item.setCeiling(4502.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
