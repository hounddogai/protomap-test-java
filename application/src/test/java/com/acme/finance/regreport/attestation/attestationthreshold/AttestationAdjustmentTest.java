package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationAdjustmentTest {
    @Test
    void startsInIdle() {
        AttestationAdjustment item = AttestationAdjustments.newAttestationAdjustment("code-861", "label-448");
        assertEquals(AttestationAdjustmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        AttestationAdjustment item = AttestationAdjustments.newAttestationAdjustment("code-861", "label-448");
        try {
            item.moveTo(AttestationAdjustmentStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationAdjustmentStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        AttestationAdjustment item = AttestationAdjustments.newAttestationAdjustment("code-861", "label-448");
        item.setStatus(AttestationAdjustmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationAdjustmentStatus.IDLE), "move");
    }
}
