package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedLiquidityProfileRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        WeightedLiquidityProfileRequiredDescriptionRule rule = new WeightedLiquidityProfileRequiredDescriptionRule("weighted liquidity profile needs a value");
        WeightedLiquidityProfile item = WeightedLiquidityProfiles.newWeightedLiquidityProfile("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
