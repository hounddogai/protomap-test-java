package com.acme.finance.spendctl.policybreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPolicyBreachManifestTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        BatchedPolicyBreachManifestTimezoneLengthRule rule = new BatchedPolicyBreachManifestTimezoneLengthRule(120);
        BatchedPolicyBreachManifest item = BatchedPolicyBreachManifests.newBatchedPolicyBreachManifest("x", "y");
        item.setTimezone("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
