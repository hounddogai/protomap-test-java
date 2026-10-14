package com.acme.finance.leasing.lease.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseWindowNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LeaseWindowNameLengthRule rule = new LeaseWindowNameLengthRule(86400);
        LeaseWindow item = LeaseWindows.newLeaseWindow("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
