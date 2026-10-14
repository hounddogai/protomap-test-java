package com.acme.finance.closeops.reconciliation.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationTierTest {
    @Test
    void startsInProposed() {
        ReconciliationTier item = ReconciliationTiers.newReconciliationTier("code-6", "name-116");
        assertEquals(ReconciliationTierStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ReconciliationTier item = ReconciliationTiers.newReconciliationTier("code-6", "name-116");
        try {
            item.moveTo(ReconciliationTierStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationTierStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ReconciliationTier item = ReconciliationTiers.newReconciliationTier("code-6", "name-116");
        item.setStatus(ReconciliationTierStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationTierStatus.PROPOSED), "move");
    }
}
