package com.acme.finance.leasing.lease.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LeaseRuleCodeLengthRule rule = new LeaseRuleCodeLengthRule(16);
        LeaseRule item = LeaseRules.newLeaseRule("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
