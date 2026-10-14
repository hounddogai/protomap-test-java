package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityQuotaTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LiquidityQuotaTitleLengthRule rule = new LiquidityQuotaTitleLengthRule(255);
        LiquidityQuota item = LiquidityQuotas.newLiquidityQuota("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
