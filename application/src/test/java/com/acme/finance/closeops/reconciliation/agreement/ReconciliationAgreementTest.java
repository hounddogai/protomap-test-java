package com.acme.finance.closeops.reconciliation.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationAgreementTest {
    @Test
    void startsInIdle() {
        ReconciliationAgreement item = ReconciliationAgreements.newReconciliationAgreement("code-655", "name-326");
        assertEquals(ReconciliationAgreementStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        ReconciliationAgreement item = ReconciliationAgreements.newReconciliationAgreement("code-655", "name-326");
        try {
            item.moveTo(ReconciliationAgreementStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationAgreementStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ReconciliationAgreement item = ReconciliationAgreements.newReconciliationAgreement("code-655", "name-326");
        item.setStatus(ReconciliationAgreementStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationAgreementStatus.IDLE), "move");
    }
}
