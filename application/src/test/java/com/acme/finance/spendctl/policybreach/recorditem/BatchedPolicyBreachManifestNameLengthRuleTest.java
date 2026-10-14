package com.acme.finance.spendctl.policybreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPolicyBreachManifestNameLengthRuleTest {
    @Test
    void flagsALongName() {
        BatchedPolicyBreachManifestNameLengthRule rule = new BatchedPolicyBreachManifestNameLengthRule(3600);
        BatchedPolicyBreachManifest item = BatchedPolicyBreachManifests.newBatchedPolicyBreachManifest("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
