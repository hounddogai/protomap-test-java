package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedAttestationTargetNameLengthRuleTest {
    @Test
    void flagsALongName() {
        BatchedAttestationTargetNameLengthRule rule = new BatchedAttestationTargetNameLengthRule(80);
        BatchedAttestationTarget item = BatchedAttestationTargets.newBatchedAttestationTarget("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
