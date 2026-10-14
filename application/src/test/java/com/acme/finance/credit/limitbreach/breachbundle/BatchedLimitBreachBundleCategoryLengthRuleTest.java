package com.acme.finance.credit.limitbreach.breachbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedLimitBreachBundleCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        BatchedLimitBreachBundleCategoryLengthRule rule = new BatchedLimitBreachBundleCategoryLengthRule(80);
        BatchedLimitBreachBundle item = BatchedLimitBreachBundles.newBatchedLimitBreachBundle("x", "y");
        item.setCategory("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
