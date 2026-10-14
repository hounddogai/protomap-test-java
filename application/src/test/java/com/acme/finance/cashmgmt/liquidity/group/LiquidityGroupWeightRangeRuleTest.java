package com.acme.finance.cashmgmt.liquidity.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityGroupWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        LiquidityGroupWeightRangeRule rule = new LiquidityGroupWeightRangeRule(7.0, 118.9);
        LiquidityGroup item = LiquidityGroups.newLiquidityGroup("x", "y");
        item.setWeight(120.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
