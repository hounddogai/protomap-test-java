package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedAttestationCycleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        BatchedAttestationCycleRequiredLabelRule rule = new BatchedAttestationCycleRequiredLabelRule("batched attestation cycle needs a value");
        BatchedAttestationCycle item = BatchedAttestationCycles.newBatchedAttestationCycle("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
