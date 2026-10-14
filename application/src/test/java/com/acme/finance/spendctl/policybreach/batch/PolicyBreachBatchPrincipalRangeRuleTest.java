package com.acme.finance.spendctl.policybreach.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachBatchPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        PolicyBreachBatchPrincipalRangeRule rule = new PolicyBreachBatchPrincipalRangeRule(5.4, 4781.8);
        PolicyBreachBatch item = PolicyBreachBatches.newPolicyBreachBatch("x", "y");
        item.setPrincipal(4783.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
