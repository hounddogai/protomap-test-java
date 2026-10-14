package com.acme.finance.spendctl.policybreach.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachBatchApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        PolicyBreachBatchApprovalLimitRangeRule rule = new PolicyBreachBatchApprovalLimitRangeRule(8.3, 2016.9);
        PolicyBreachBatch item = PolicyBreachBatches.newPolicyBreachBatch("x", "y");
        item.setApprovalLimit(2018.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
