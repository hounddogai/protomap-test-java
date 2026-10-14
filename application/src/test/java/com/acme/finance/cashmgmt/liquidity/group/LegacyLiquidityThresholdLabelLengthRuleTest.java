package com.acme.finance.cashmgmt.liquidity.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyLiquidityThresholdLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LegacyLiquidityThresholdLabelLengthRule rule = new LegacyLiquidityThresholdLabelLengthRule(86400);
        LegacyLiquidityThreshold item = LegacyLiquidityThresholds.newLegacyLiquidityThreshold("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
