package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseScoreRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        LeaseScoreRegionLengthRule rule = new LeaseScoreRegionLengthRule(80);
        LeaseScore item = LeaseScores.newLeaseScore("x", "y");
        item.setRegion("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
