package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedAttestationTargetRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        BatchedAttestationTargetRequiredLabelRule rule = new BatchedAttestationTargetRequiredLabelRule("batched attestation target needs a value");
        BatchedAttestationTarget item = BatchedAttestationTargets.newBatchedAttestationTarget("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
