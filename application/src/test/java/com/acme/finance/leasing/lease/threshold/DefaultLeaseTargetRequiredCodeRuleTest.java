package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultLeaseTargetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DefaultLeaseTargetRequiredCodeRule rule = new DefaultLeaseTargetRequiredCodeRule("default lease target needs an entry");
        DefaultLeaseTarget item = DefaultLeaseTargets.newDefaultLeaseTarget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
