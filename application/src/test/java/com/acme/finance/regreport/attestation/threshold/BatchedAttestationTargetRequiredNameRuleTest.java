package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedAttestationTargetRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        BatchedAttestationTargetRequiredNameRule rule = new BatchedAttestationTargetRequiredNameRule("batched attestation target needs this field");
        BatchedAttestationTarget item = BatchedAttestationTargets.newBatchedAttestationTarget("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
