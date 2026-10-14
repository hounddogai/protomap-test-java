package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalLiquidityMappingRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        GlobalLiquidityMappingRequiredRegionRule rule = new GlobalLiquidityMappingRequiredRegionRule("global liquidity mapping needs a value");
        GlobalLiquidityMapping item = GlobalLiquidityMappings.newGlobalLiquidityMapping("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
