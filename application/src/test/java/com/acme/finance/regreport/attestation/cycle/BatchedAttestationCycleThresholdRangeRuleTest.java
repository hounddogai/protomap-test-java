package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedAttestationCycleThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        BatchedAttestationCycleThresholdRangeRule rule = new BatchedAttestationCycleThresholdRangeRule(4.9, 4301.3);
        BatchedAttestationCycle item = BatchedAttestationCycles.newBatchedAttestationCycle("x", "y");
        item.setThreshold(4302.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
