package com.acme.finance.credit.limitbreach.breachagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedLimitBreachAdjustmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedLimitBreachAdjustmentCodeLengthRule rule = new BatchedLimitBreachAdjustmentCodeLengthRule(255);
        BatchedLimitBreachAdjustment item = BatchedLimitBreachAdjustments.newBatchedLimitBreachAdjustment("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
