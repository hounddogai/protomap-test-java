package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentClaimRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CommitmentClaimRequiredCodeRule rule = new CommitmentClaimRequiredCodeRule("commitment claim needs this field");
        CommitmentClaim item = CommitmentClaims.newCommitmentClaim("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
