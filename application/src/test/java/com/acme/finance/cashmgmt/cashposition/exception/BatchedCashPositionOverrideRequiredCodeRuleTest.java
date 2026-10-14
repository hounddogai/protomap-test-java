package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedCashPositionOverrideRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedCashPositionOverrideRequiredCodeRule rule = new BatchedCashPositionOverrideRequiredCodeRule("batched cash position override needs a value");
        BatchedCashPositionOverride item = BatchedCashPositionOverrides.newBatchedCashPositionOverride("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
