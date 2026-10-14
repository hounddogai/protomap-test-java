package com.acme.finance.taxops.taxreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedTaxReturnBatchAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        CappedTaxReturnBatchAttemptsRangeRule rule = new CappedTaxReturnBatchAttemptsRangeRule(16, 255);
        CappedTaxReturnBatch item = CappedTaxReturnBatches.newCappedTaxReturnBatch("x", "y");
        item.setAttempts(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
