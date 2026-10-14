package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptVarianceRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        ReceiptVarianceRatioRangeRule rule = new ReceiptVarianceRatioRangeRule(0.1, 4037.5);
        ReceiptVariance item = ReceiptVariances.newReceiptVariance("x", "y");
        item.setRatio(4039.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
