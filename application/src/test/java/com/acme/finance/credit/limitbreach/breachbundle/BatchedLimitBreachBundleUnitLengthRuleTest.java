package com.acme.finance.credit.limitbreach.breachbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedLimitBreachBundleUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        BatchedLimitBreachBundleUnitLengthRule rule = new BatchedLimitBreachBundleUnitLengthRule(86400);
        BatchedLimitBreachBundle item = BatchedLimitBreachBundles.newBatchedLimitBreachBundle("x", "y");
        item.setUnit("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
