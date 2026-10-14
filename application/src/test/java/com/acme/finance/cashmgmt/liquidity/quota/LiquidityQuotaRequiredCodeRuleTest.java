package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityQuotaRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LiquidityQuotaRequiredCodeRule rule = new LiquidityQuotaRequiredCodeRule("liquidity quota needs this field");
        LiquidityQuota item = LiquidityQuotas.newLiquidityQuota("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
