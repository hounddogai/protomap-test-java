package com.acme.finance.leasing.lease.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseBaselineNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LeaseBaselineNameLengthRule rule = new LeaseBaselineNameLengthRule(1000);
        LeaseBaseline item = LeaseBaselines.newLeaseBaseline("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
