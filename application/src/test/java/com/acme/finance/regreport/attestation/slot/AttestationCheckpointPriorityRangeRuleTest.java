package com.acme.finance.regreport.attestation.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationCheckpointPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        AttestationCheckpointPriorityRangeRule rule = new AttestationCheckpointPriorityRangeRule(255, 86400);
        AttestationCheckpoint item = AttestationCheckpoints.newAttestationCheckpoint("x", "y");
        item.setPriority(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
