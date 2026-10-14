package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachManifestBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        PolicyBreachManifestBatchSizeRangeRule rule = new PolicyBreachManifestBatchSizeRangeRule(32, 1000);
        PolicyBreachManifest item = PolicyBreachManifests.newPolicyBreachManifest("x", "y");
        item.setBatchSize(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
