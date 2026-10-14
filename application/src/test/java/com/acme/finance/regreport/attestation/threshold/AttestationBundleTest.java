package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationBundleTest {
    @Test
    void startsInNew() {
        AttestationBundle item = AttestationBundles.newAttestationBundle("code-742", "title-380");
        assertEquals(AttestationBundleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        AttestationBundle item = AttestationBundles.newAttestationBundle("code-742", "title-380");
        try {
            item.moveTo(AttestationBundleStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationBundleStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AttestationBundle item = AttestationBundles.newAttestationBundle("code-742", "title-380");
        item.setStatus(AttestationBundleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationBundleStatus.NEW), "move");
    }
}
