package com.acme.finance.investor.distribution.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionAdjustmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DistributionAdjustmentRequiredCodeRule rule = new DistributionAdjustmentRequiredCodeRule("distribution adjustment needs a value");
        DistributionAdjustment item = DistributionAdjustments.newDistributionAdjustment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
