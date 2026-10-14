package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedAttestationCycleUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        BatchedAttestationCycleUnitLengthRule rule = new BatchedAttestationCycleUnitLengthRule(16);
        BatchedAttestationCycle item = BatchedAttestationCycles.newBatchedAttestationCycle("x", "y");
        item.setUnit("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
