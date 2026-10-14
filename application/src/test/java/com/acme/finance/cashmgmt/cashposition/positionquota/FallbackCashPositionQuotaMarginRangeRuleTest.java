package com.acme.finance.cashmgmt.cashposition.positionquota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackCashPositionQuotaMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        FallbackCashPositionQuotaMarginRangeRule rule = new FallbackCashPositionQuotaMarginRangeRule(6.0, 4987.5);
        FallbackCashPositionQuota item = FallbackCashPositionQuotas.newFallbackCashPositionQuota("x", "y");
        item.setMargin(4989.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
