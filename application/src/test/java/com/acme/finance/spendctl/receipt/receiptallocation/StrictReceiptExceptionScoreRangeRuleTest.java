package com.acme.finance.spendctl.receipt.receiptallocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictReceiptExceptionScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        StrictReceiptExceptionScoreRangeRule rule = new StrictReceiptExceptionScoreRangeRule(5.0, 3448.9);
        StrictReceiptException item = StrictReceiptExceptions.newStrictReceiptException("x", "y");
        item.setScore(3450.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
