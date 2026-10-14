package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityMappingCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LiquidityMappingCodeLengthRule rule = new LiquidityMappingCodeLengthRule(3600);
        LiquidityMapping item = LiquidityMappings.newLiquidityMapping("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
