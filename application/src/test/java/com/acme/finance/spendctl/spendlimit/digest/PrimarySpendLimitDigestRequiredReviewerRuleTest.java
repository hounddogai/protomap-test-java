package com.acme.finance.spendctl.spendlimit.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySpendLimitDigestRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        PrimarySpendLimitDigestRequiredReviewerRule rule = new PrimarySpendLimitDigestRequiredReviewerRule("primary spend limit digest needs an entry");
        PrimarySpendLimitDigest item = PrimarySpendLimitDigests.newPrimarySpendLimitDigest("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
