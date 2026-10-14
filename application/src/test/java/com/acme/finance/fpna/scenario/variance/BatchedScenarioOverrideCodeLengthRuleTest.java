package com.acme.finance.fpna.scenario.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedScenarioOverrideCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedScenarioOverrideCodeLengthRule rule = new BatchedScenarioOverrideCodeLengthRule(120);
        BatchedScenarioOverride item = BatchedScenarioOverrides.newBatchedScenarioOverride("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
