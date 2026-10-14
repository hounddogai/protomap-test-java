package com.acme.finance.cashmgmt.cashposition.positionquota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackCashPositionQuotaBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        FallbackCashPositionQuotaBatchSizeRangeRule rule = new FallbackCashPositionQuotaBatchSizeRangeRule(80, 1000);
        FallbackCashPositionQuota item = FallbackCashPositionQuotas.newFallbackCashPositionQuota("x", "y");
        item.setBatchSize(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
