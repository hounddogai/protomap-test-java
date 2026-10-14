package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedLiquidityProfileRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        WeightedLiquidityProfileRequiredCounterpartyRule rule = new WeightedLiquidityProfileRequiredCounterpartyRule("weighted liquidity profile needs a value");
        WeightedLiquidityProfile item = WeightedLiquidityProfiles.newWeightedLiquidityProfile("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
