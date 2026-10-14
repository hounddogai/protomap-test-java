package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationOverrideTest {
    @Test
    void startsInProposed() {
        ReconciliationOverride item = ReconciliationOverrides.newReconciliationOverride("code-875", "label-608");
        assertEquals(ReconciliationOverrideStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ReconciliationOverride item = ReconciliationOverrides.newReconciliationOverride("code-875", "label-608");
        try {
            item.moveTo(ReconciliationOverrideStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationOverrideStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ReconciliationOverride item = ReconciliationOverrides.newReconciliationOverride("code-875", "label-608");
        item.setStatus(ReconciliationOverrideStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationOverrideStatus.PROPOSED), "move");
    }
}
