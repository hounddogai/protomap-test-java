package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedCashPositionOverrideCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        BatchedCashPositionOverrideCounterpartyLengthRule rule = new BatchedCashPositionOverrideCounterpartyLengthRule(32);
        BatchedCashPositionOverride item = BatchedCashPositionOverrides.newBatchedCashPositionOverride("x", "y");
        item.setCounterparty("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
