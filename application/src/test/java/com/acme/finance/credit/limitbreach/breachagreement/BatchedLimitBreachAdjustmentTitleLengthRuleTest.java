package com.acme.finance.credit.limitbreach.breachagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedLimitBreachAdjustmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        BatchedLimitBreachAdjustmentTitleLengthRule rule = new BatchedLimitBreachAdjustmentTitleLengthRule(3600);
        BatchedLimitBreachAdjustment item = BatchedLimitBreachAdjustments.newBatchedLimitBreachAdjustment("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
