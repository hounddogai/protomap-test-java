package com.acme.finance.credit.limitbreach.breachbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedLimitBreachBundleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedLimitBreachBundleCodeLengthRule rule = new BatchedLimitBreachBundleCodeLengthRule(32);
        BatchedLimitBreachBundle item = BatchedLimitBreachBundles.newBatchedLimitBreachBundle("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
