package com.acme.finance.closeops.reconciliation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientReconciliationBaselineTest {
    @Test
    void startsInCreated() {
        LenientReconciliationBaseline item = LenientReconciliationBaselines.newLenientReconciliationBaseline("code-60", "label-909");
        assertEquals(LenientReconciliationBaselineStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        LenientReconciliationBaseline item = LenientReconciliationBaselines.newLenientReconciliationBaseline("code-60", "label-909");
        try {
            item.moveTo(LenientReconciliationBaselineStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientReconciliationBaselineStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LenientReconciliationBaseline item = LenientReconciliationBaselines.newLenientReconciliationBaseline("code-60", "label-909");
        item.setStatus(LenientReconciliationBaselineStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientReconciliationBaselineStatus.CREATED), "move");
    }
}
