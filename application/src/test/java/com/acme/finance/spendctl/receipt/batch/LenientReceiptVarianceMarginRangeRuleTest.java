package com.acme.finance.spendctl.receipt.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientReceiptVarianceMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        LenientReceiptVarianceMarginRangeRule rule = new LenientReceiptVarianceMarginRangeRule(2.6, 1310.9);
        LenientReceiptVariance item = LenientReceiptVariances.newLenientReceiptVariance("x", "y");
        item.setMargin(1312.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
