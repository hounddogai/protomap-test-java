package com.acme.finance.cashmgmt.liquidity.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityAllocationChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        LiquidityAllocationChannelLengthRule rule = new LiquidityAllocationChannelLengthRule(64);
        LiquidityAllocation item = LiquidityAllocations.newLiquidityAllocation("x", "y");
        item.setChannel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
