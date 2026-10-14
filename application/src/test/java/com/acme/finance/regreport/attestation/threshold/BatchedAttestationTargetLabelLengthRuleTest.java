package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedAttestationTargetLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        BatchedAttestationTargetLabelLengthRule rule = new BatchedAttestationTargetLabelLengthRule(64);
        BatchedAttestationTarget item = BatchedAttestationTargets.newBatchedAttestationTarget("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
