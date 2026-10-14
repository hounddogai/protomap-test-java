package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptVarianceCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        ReceiptVarianceCapacityRangeRule rule = new ReceiptVarianceCapacityRangeRule(16, 80);
        ReceiptVariance item = ReceiptVariances.newReceiptVariance("x", "y");
        item.setCapacity(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
