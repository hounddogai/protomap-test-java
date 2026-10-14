package com.acme.finance.spendctl.policybreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPolicyBreachManifestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        BatchedPolicyBreachManifestRequiredNameRule rule = new BatchedPolicyBreachManifestRequiredNameRule("batched policy breach manifest needs this field");
        BatchedPolicyBreachManifest item = BatchedPolicyBreachManifests.newBatchedPolicyBreachManifest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
