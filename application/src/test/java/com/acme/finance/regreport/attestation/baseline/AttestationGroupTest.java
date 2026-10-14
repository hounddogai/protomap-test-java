package com.acme.finance.regreport.attestation.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationGroupTest {
    @Test
    void startsInIdle() {
        AttestationGroup item = AttestationGroups.newAttestationGroup("code-480", "name-50");
        assertEquals(AttestationGroupStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        AttestationGroup item = AttestationGroups.newAttestationGroup("code-480", "name-50");
        try {
            item.moveTo(AttestationGroupStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationGroupStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        AttestationGroup item = AttestationGroups.newAttestationGroup("code-480", "name-50");
        item.setStatus(AttestationGroupStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationGroupStatus.IDLE), "move");
    }
}
