package com.acme.finance.fpna.scenario.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedScenarioOverrideCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        BatchedScenarioOverrideCategoryLengthRule rule = new BatchedScenarioOverrideCategoryLengthRule(3600);
        BatchedScenarioOverride item = BatchedScenarioOverrides.newBatchedScenarioOverride("x", "y");
        item.setCategory("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
