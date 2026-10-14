package com.acme.finance.leasing.lease.leaseplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedLeaseRuleGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        WeightedLeaseRuleGlAccountLengthRule rule = new WeightedLeaseRuleGlAccountLengthRule(80);
        WeightedLeaseRule item = WeightedLeaseRules.newWeightedLeaseRule("x", "y");
        item.setGlAccount("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
