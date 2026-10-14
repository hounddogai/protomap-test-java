package com.acme.finance.investor.distribution.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionAdjustmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DistributionAdjustmentCodeLengthRule rule = new DistributionAdjustmentCodeLengthRule(1000);
        DistributionAdjustment item = DistributionAdjustments.newDistributionAdjustment("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
