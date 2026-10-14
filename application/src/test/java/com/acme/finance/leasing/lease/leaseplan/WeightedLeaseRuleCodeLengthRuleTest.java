package com.acme.finance.leasing.lease.leaseplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedLeaseRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WeightedLeaseRuleCodeLengthRule rule = new WeightedLeaseRuleCodeLengthRule(3600);
        WeightedLeaseRule item = WeightedLeaseRules.newWeightedLeaseRule("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
