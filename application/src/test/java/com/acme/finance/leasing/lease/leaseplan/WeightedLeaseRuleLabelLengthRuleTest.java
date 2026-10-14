package com.acme.finance.leasing.lease.leaseplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedLeaseRuleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        WeightedLeaseRuleLabelLengthRule rule = new WeightedLeaseRuleLabelLengthRule(120);
        WeightedLeaseRule item = WeightedLeaseRules.newWeightedLeaseRule("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
