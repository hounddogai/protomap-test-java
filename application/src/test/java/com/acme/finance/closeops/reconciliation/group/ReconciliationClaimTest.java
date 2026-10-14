package com.acme.finance.closeops.reconciliation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationClaimTest {
    @Test
    void startsInRequested() {
        ReconciliationClaim item = ReconciliationClaims.newReconciliationClaim("code-24", "label-818");
        assertEquals(ReconciliationClaimStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        ReconciliationClaim item = ReconciliationClaims.newReconciliationClaim("code-24", "label-818");
        try {
            item.moveTo(ReconciliationClaimStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationClaimStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ReconciliationClaim item = ReconciliationClaims.newReconciliationClaim("code-24", "label-818");
        item.setStatus(ReconciliationClaimStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationClaimStatus.REQUESTED), "move");
    }
}
