package com.acme.finance.spendctl.policybreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachBatchNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PolicyBreachBatchNameLengthRule rule = new PolicyBreachBatchNameLengthRule(120);
        PolicyBreachBatch item = PolicyBreachBatches.newPolicyBreachBatch("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
