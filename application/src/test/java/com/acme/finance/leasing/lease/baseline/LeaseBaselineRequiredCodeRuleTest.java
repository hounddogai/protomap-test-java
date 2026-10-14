package com.acme.finance.leasing.lease.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseBaselineRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LeaseBaselineRequiredCodeRule rule = new LeaseBaselineRequiredCodeRule("lease baseline needs an entry");
        LeaseBaseline item = LeaseBaselines.newLeaseBaseline("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
