package com.acme.finance.regreport.attestation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationManifestTest {
    @Test
    void startsInRequested() {
        AttestationManifest item = AttestationManifests.newAttestationManifest("code-721", "label-798");
        assertEquals(AttestationManifestStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        AttestationManifest item = AttestationManifests.newAttestationManifest("code-721", "label-798");
        try {
            item.moveTo(AttestationManifestStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationManifestStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AttestationManifest item = AttestationManifests.newAttestationManifest("code-721", "label-798");
        item.setStatus(AttestationManifestStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationManifestStatus.REQUESTED), "move");
    }
}
