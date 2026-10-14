package com.acme.finance.revrec.billing.billingdigest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualBillingPolicyBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        ManualBillingPolicyBatchSizeRangeRule rule = new ManualBillingPolicyBatchSizeRangeRule(64, 80);
        ManualBillingPolicy item = ManualBillingPolicies.newManualBillingPolicy("x", "y");
        item.setBatchSize(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
