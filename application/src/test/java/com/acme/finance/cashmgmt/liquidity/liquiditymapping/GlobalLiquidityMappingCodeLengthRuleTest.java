package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalLiquidityMappingCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalLiquidityMappingCodeLengthRule rule = new GlobalLiquidityMappingCodeLengthRule(64);
        GlobalLiquidityMapping item = GlobalLiquidityMappings.newGlobalLiquidityMapping("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
