package com.acme.finance.spendctl.spendlimit.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitQuotaReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        SpendLimitQuotaReviewerLengthRule rule = new SpendLimitQuotaReviewerLengthRule(86400);
        SpendLimitQuota item = SpendLimitQuotas.newSpendLimitQuota("x", "y");
        item.setReviewer("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
