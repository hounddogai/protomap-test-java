package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseScoreRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LeaseScoreRequiredCodeRule rule = new LeaseScoreRequiredCodeRule("lease score needs this field");
        LeaseScore item = LeaseScores.newLeaseScore("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
