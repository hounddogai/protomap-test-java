package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultAttestationClaimTest {
    @Test
    void startsInOpen() {
        DefaultAttestationClaim item = DefaultAttestationClaims.newDefaultAttestationClaim("code-245", "title-137");
        assertEquals(DefaultAttestationClaimStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        DefaultAttestationClaim item = DefaultAttestationClaims.newDefaultAttestationClaim("code-245", "title-137");
        try {
            item.moveTo(DefaultAttestationClaimStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultAttestationClaimStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        DefaultAttestationClaim item = DefaultAttestationClaims.newDefaultAttestationClaim("code-245", "title-137");
        item.setStatus(DefaultAttestationClaimStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultAttestationClaimStatus.OPEN), "move");
    }
}
