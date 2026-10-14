package com.acme.finance.credit.limitbreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachBatchNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LimitBreachBatchNameLengthRule rule = new LimitBreachBatchNameLengthRule(16);
        LimitBreachBatch item = LimitBreachBatches.newLimitBreachBatch("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
