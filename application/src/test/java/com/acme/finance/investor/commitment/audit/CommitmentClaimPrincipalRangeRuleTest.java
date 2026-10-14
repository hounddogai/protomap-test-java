package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentClaimPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        CommitmentClaimPrincipalRangeRule rule = new CommitmentClaimPrincipalRangeRule(7.0, 4309.5);
        CommitmentClaim item = CommitmentClaims.newCommitmentClaim("x", "y");
        item.setPrincipal(4311.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
