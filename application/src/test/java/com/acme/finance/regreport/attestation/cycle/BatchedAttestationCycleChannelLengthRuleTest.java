package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedAttestationCycleChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        BatchedAttestationCycleChannelLengthRule rule = new BatchedAttestationCycleChannelLengthRule(16);
        BatchedAttestationCycle item = BatchedAttestationCycles.newBatchedAttestationCycle("x", "y");
        item.setChannel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
