package com.acme.finance.cashmgmt.pool.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolDigestRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        PoolDigestRequiredReviewerRule rule = new PoolDigestRequiredReviewerRule("pool digest needs an entry");
        PoolDigest item = PoolDigests.newPoolDigest("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
