package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalLiquidityRequestDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        SeasonalLiquidityRequestDescriptionLengthRule rule = new SeasonalLiquidityRequestDescriptionLengthRule(64);
        SeasonalLiquidityRequest item = SeasonalLiquidityRequests.newSeasonalLiquidityRequest("x", "y");
        item.setDescription("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
