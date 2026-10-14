package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalLiquidityRequestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SeasonalLiquidityRequestCodeLengthRule rule = new SeasonalLiquidityRequestCodeLengthRule(3600);
        SeasonalLiquidityRequest item = SeasonalLiquidityRequests.newSeasonalLiquidityRequest("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
