package com.acme.finance.cashmgmt.liquidity.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityRequestTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        LiquidityRequestTenorDaysRangeRule rule = new LiquidityRequestTenorDaysRangeRule(16, 3600);
        LiquidityRequest item = LiquidityRequests.newLiquidityRequest("x", "y");
        item.setTenorDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
