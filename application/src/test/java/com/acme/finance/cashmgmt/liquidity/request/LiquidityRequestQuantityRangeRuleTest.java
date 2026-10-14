package com.acme.finance.cashmgmt.liquidity.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityRequestQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        LiquidityRequestQuantityRangeRule rule = new LiquidityRequestQuantityRangeRule(32, 32);
        LiquidityRequest item = LiquidityRequests.newLiquidityRequest("x", "y");
        item.setQuantity(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
