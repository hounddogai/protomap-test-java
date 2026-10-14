package com.acme.finance.fpna.scenario.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedScenarioOverrideRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        BatchedScenarioOverrideRequiredCategoryRule rule = new BatchedScenarioOverrideRequiredCategoryRule("batched scenario override needs this field");
        BatchedScenarioOverride item = BatchedScenarioOverrides.newBatchedScenarioOverride("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
