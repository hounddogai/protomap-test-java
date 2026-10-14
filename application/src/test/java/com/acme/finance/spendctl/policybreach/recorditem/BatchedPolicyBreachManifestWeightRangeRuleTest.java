package com.acme.finance.spendctl.policybreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPolicyBreachManifestWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        BatchedPolicyBreachManifestWeightRangeRule rule = new BatchedPolicyBreachManifestWeightRangeRule(6.7, 831.6);
        BatchedPolicyBreachManifest item = BatchedPolicyBreachManifests.newBatchedPolicyBreachManifest("x", "y");
        item.setWeight(833.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
