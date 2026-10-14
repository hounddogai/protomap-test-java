package com.acme.finance.spendctl.policybreach.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachBatchExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        PolicyBreachBatchExpiresAtRangeRule rule = new PolicyBreachBatchExpiresAtRangeRule(80, 3600);
        PolicyBreachBatch item = PolicyBreachBatches.newPolicyBreachBatch("x", "y");
        item.setExpiresAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
