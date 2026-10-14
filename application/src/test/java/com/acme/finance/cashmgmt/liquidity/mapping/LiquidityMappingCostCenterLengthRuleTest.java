package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityMappingCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        LiquidityMappingCostCenterLengthRule rule = new LiquidityMappingCostCenterLengthRule(255);
        LiquidityMapping item = LiquidityMappings.newLiquidityMapping("x", "y");
        item.setCostCenter("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
