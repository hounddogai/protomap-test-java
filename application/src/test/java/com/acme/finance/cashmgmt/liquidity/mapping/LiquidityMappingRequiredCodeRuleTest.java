package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityMappingRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LiquidityMappingRequiredCodeRule rule = new LiquidityMappingRequiredCodeRule("liquidity mapping needs a value");
        LiquidityMapping item = LiquidityMappings.newLiquidityMapping("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
