package com.acme.finance.leasing.lease.leaserollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredLeaseRollupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TieredLeaseRollupCodeLengthRule rule = new TieredLeaseRollupCodeLengthRule(32);
        TieredLeaseRollup item = TieredLeaseRollups.newTieredLeaseRollup("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
