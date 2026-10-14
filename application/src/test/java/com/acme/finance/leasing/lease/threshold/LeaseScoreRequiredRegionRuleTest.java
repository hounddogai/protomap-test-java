package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseScoreRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        LeaseScoreRequiredRegionRule rule = new LeaseScoreRequiredRegionRule("lease score needs an entry");
        LeaseScore item = LeaseScores.newLeaseScore("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
