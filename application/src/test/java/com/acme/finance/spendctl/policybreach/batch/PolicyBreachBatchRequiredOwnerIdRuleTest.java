package com.acme.finance.spendctl.policybreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachBatchRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        PolicyBreachBatchRequiredOwnerIdRule rule = new PolicyBreachBatchRequiredOwnerIdRule("policy breach batch needs a value");
        PolicyBreachBatch item = PolicyBreachBatches.newPolicyBreachBatch("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
