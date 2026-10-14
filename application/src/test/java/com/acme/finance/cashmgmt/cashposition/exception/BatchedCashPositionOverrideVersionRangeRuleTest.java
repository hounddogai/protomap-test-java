package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCashPositionOverrideVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        BatchedCashPositionOverrideVersionRangeRule rule = new BatchedCashPositionOverrideVersionRangeRule(1000, 3600);
        BatchedCashPositionOverride item = BatchedCashPositionOverrides.newBatchedCashPositionOverride("x", "y");
        item.setVersion(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
