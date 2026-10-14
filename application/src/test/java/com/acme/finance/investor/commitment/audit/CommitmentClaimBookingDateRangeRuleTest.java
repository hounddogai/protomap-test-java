package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentClaimBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        CommitmentClaimBookingDateRangeRule rule = new CommitmentClaimBookingDateRangeRule(16, 255);
        CommitmentClaim item = CommitmentClaims.newCommitmentClaim("x", "y");
        item.setBookingDate(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
