package com.acme.finance.regreport.attestation.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationTierTest {
    @Test
    void startsInProposed() {
        AttestationTier item = AttestationTiers.newAttestationTier("code-434", "title-304");
        assertEquals(AttestationTierStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        AttestationTier item = AttestationTiers.newAttestationTier("code-434", "title-304");
        try {
            item.moveTo(AttestationTierStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationTierStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AttestationTier item = AttestationTiers.newAttestationTier("code-434", "title-304");
        item.setStatus(AttestationTierStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationTierStatus.PROPOSED), "move");
    }
}
