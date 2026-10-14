package com.acme.finance.investor.distribution.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionAdjustmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        DistributionAdjustmentRequiredLabelRule rule = new DistributionAdjustmentRequiredLabelRule("distribution adjustment needs this field");
        DistributionAdjustment item = DistributionAdjustments.newDistributionAdjustment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
