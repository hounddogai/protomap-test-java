package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalLiquidityRequestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalLiquidityRequestRequiredCodeRule rule = new SeasonalLiquidityRequestRequiredCodeRule("seasonal liquidity request needs an entry");
        SeasonalLiquidityRequest item = SeasonalLiquidityRequests.newSeasonalLiquidityRequest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
