package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityQuotaRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LiquidityQuotaRequiredLabelRule rule = new LiquidityQuotaRequiredLabelRule("liquidity quota needs this field");
        LiquidityQuota item = LiquidityQuotas.newLiquidityQuota("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
