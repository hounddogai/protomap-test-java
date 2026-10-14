package com.acme.finance.cashmgmt.liquidity.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedLiquidityVarianceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CappedLiquidityVarianceCodeLengthRule rule = new CappedLiquidityVarianceCodeLengthRule(16);
        CappedLiquidityVariance item = CappedLiquidityVariances.newCappedLiquidityVariance("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
