package com.acme.finance.cashmgmt.liquidity.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityRequestExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        LiquidityRequestExposureRangeRule rule = new LiquidityRequestExposureRangeRule(9.6, 1733.7);
        LiquidityRequest item = LiquidityRequests.newLiquidityRequest("x", "y");
        item.setExposure(1735.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
