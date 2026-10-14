package com.acme.finance.regreport.attestation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictAttestationClaimTest {
    @Test
    void startsInRequested() {
        StrictAttestationClaim item = StrictAttestationClaims.newStrictAttestationClaim("code-101", "name-149");
        assertEquals(StrictAttestationClaimStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        StrictAttestationClaim item = StrictAttestationClaims.newStrictAttestationClaim("code-101", "name-149");
        try {
            item.moveTo(StrictAttestationClaimStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictAttestationClaimStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        StrictAttestationClaim item = StrictAttestationClaims.newStrictAttestationClaim("code-101", "name-149");
        item.setStatus(StrictAttestationClaimStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictAttestationClaimStatus.REQUESTED), "move");
    }
}
