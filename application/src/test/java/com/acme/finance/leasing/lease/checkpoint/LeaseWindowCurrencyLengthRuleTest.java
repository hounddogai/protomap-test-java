package com.acme.finance.leasing.lease.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseWindowCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        LeaseWindowCurrencyLengthRule rule = new LeaseWindowCurrencyLengthRule(80);
        LeaseWindow item = LeaseWindows.newLeaseWindow("x", "y");
        item.setCurrency("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
