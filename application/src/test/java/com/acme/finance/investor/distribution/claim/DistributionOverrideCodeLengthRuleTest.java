package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionOverrideCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DistributionOverrideCodeLengthRule rule = new DistributionOverrideCodeLengthRule(86400);
        DistributionOverride item = DistributionOverrides.newDistributionOverride("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
