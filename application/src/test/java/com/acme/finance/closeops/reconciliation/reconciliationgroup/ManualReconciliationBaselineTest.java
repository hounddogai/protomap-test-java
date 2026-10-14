package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualReconciliationBaselineTest {
    @Test
    void startsInProposed() {
        ManualReconciliationBaseline item = ManualReconciliationBaselines.newManualReconciliationBaseline("code-141", "title-331");
        assertEquals(ManualReconciliationBaselineStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ManualReconciliationBaseline item = ManualReconciliationBaselines.newManualReconciliationBaseline("code-141", "title-331");
        try {
            item.moveTo(ManualReconciliationBaselineStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualReconciliationBaselineStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ManualReconciliationBaseline item = ManualReconciliationBaselines.newManualReconciliationBaseline("code-141", "title-331");
        item.setStatus(ManualReconciliationBaselineStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualReconciliationBaselineStatus.PROPOSED), "move");
    }
}
