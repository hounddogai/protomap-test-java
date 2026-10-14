package com.acme.finance.cashmgmt.pool.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolDigestReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        PoolDigestReviewerLengthRule rule = new PoolDigestReviewerLengthRule(120);
        PoolDigest item = PoolDigests.newPoolDigest("x", "y");
        item.setReviewer("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
