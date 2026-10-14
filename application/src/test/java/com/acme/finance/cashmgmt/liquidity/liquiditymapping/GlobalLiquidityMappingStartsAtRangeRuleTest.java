package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalLiquidityMappingStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        GlobalLiquidityMappingStartsAtRangeRule rule = new GlobalLiquidityMappingStartsAtRangeRule(16, 120);
        GlobalLiquidityMapping item = GlobalLiquidityMappings.newGlobalLiquidityMapping("x", "y");
        item.setStartsAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
