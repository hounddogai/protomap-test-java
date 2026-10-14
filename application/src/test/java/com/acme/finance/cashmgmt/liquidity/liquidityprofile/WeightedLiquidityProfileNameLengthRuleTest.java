package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedLiquidityProfileNameLengthRuleTest {
    @Test
    void flagsALongName() {
        WeightedLiquidityProfileNameLengthRule rule = new WeightedLiquidityProfileNameLengthRule(86400);
        WeightedLiquidityProfile item = WeightedLiquidityProfiles.newWeightedLiquidityProfile("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
