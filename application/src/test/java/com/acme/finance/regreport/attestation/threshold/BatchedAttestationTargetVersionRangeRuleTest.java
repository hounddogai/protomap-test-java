package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedAttestationTargetVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        BatchedAttestationTargetVersionRangeRule rule = new BatchedAttestationTargetVersionRangeRule(16, 86400);
        BatchedAttestationTarget item = BatchedAttestationTargets.newBatchedAttestationTarget("x", "y");
        item.setVersion(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
