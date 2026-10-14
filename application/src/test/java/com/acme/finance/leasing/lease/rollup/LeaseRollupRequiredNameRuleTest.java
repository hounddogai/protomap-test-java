package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseRollupRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LeaseRollupRequiredNameRule rule = new LeaseRollupRequiredNameRule("lease rollup needs this field");
        LeaseRollup item = LeaseRollups.newLeaseRollup("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
