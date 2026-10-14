package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryAttestationTargetTest {
    @Test
    void startsInIdle() {
        PrimaryAttestationTarget item = PrimaryAttestationTargets.newPrimaryAttestationTarget("code-587", "label-617");
        assertEquals(PrimaryAttestationTargetStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        PrimaryAttestationTarget item = PrimaryAttestationTargets.newPrimaryAttestationTarget("code-587", "label-617");
        try {
            item.moveTo(PrimaryAttestationTargetStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryAttestationTargetStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PrimaryAttestationTarget item = PrimaryAttestationTargets.newPrimaryAttestationTarget("code-587", "label-617");
        item.setStatus(PrimaryAttestationTargetStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryAttestationTargetStatus.IDLE), "move");
    }
}
