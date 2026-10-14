package com.acme.finance.regreport.attestation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationCycleTest {
    @Test
    void startsInRequested() {
        AttestationCycle item = AttestationCycles.newAttestationCycle("code-438", "title-422");
        assertEquals(AttestationCycleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        AttestationCycle item = AttestationCycles.newAttestationCycle("code-438", "title-422");
        try {
            item.moveTo(AttestationCycleStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationCycleStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AttestationCycle item = AttestationCycles.newAttestationCycle("code-438", "title-422");
        item.setStatus(AttestationCycleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationCycleStatus.REQUESTED), "move");
    }
}
