package com.acme.finance.regreport.attestation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationDigestTest {
    @Test
    void startsInRequested() {
        AttestationDigest item = AttestationDigests.newAttestationDigest("code-861", "title-188");
        assertEquals(AttestationDigestStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        AttestationDigest item = AttestationDigests.newAttestationDigest("code-861", "title-188");
        try {
            item.moveTo(AttestationDigestStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationDigestStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AttestationDigest item = AttestationDigests.newAttestationDigest("code-861", "title-188");
        item.setStatus(AttestationDigestStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationDigestStatus.REQUESTED), "move");
    }
}
