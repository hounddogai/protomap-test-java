package com.acme.finance.investor.commitment.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentDigestWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        CommitmentDigestWindowDaysRangeRule rule = new CommitmentDigestWindowDaysRangeRule(1000, 86400);
        CommitmentDigest item = CommitmentDigests.newCommitmentDigest("x", "y");
        item.setWindowDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
