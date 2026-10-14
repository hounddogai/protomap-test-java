package com.acme.finance.cashmgmt.liquidity.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedLiquidityVarianceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedLiquidityVarianceRequiredCodeRule rule = new CappedLiquidityVarianceRequiredCodeRule("capped liquidity variance needs an entry");
        CappedLiquidityVariance item = CappedLiquidityVariances.newCappedLiquidityVariance("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
