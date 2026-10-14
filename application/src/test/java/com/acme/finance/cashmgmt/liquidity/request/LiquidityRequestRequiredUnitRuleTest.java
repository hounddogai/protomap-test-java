package com.acme.finance.cashmgmt.liquidity.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityRequestRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        LiquidityRequestRequiredUnitRule rule = new LiquidityRequestRequiredUnitRule("liquidity request needs an entry");
        LiquidityRequest item = LiquidityRequests.newLiquidityRequest("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
