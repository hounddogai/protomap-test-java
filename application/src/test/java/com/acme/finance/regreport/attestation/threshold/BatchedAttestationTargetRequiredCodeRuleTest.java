package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedAttestationTargetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedAttestationTargetRequiredCodeRule rule = new BatchedAttestationTargetRequiredCodeRule("batched attestation target needs this field");
        BatchedAttestationTarget item = BatchedAttestationTargets.newBatchedAttestationTarget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
