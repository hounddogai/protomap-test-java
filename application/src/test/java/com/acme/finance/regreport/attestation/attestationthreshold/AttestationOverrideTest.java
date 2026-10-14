package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationOverrideTest {
    @Test
    void startsInNew() {
        AttestationOverride item = AttestationOverrides.newAttestationOverride("code-138", "label-741");
        assertEquals(AttestationOverrideStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        AttestationOverride item = AttestationOverrides.newAttestationOverride("code-138", "label-741");
        try {
            item.moveTo(AttestationOverrideStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationOverrideStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AttestationOverride item = AttestationOverrides.newAttestationOverride("code-138", "label-741");
        item.setStatus(AttestationOverrideStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationOverrideStatus.NEW), "move");
    }
}
