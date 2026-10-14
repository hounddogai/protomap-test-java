package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultLeaseTargetRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        DefaultLeaseTargetRequiredUnitRule rule = new DefaultLeaseTargetRequiredUnitRule("default lease target needs this field");
        DefaultLeaseTarget item = DefaultLeaseTargets.newDefaultLeaseTarget("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
