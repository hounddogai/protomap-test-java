package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityEntryWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        LiquidityEntryWeightRangeRule rule = new LiquidityEntryWeightRangeRule(1.2, 3476.9);
        LiquidityEntry item = LiquidityEntries.newLiquidityEntry("x", "y");
        item.setWeight(3478.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
