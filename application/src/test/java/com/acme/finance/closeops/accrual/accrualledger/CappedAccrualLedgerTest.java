package com.acme.finance.closeops.accrual.accrualledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedAccrualLedgerTest {
    @Test
    void startsInDraft() {
        CappedAccrualLedger item = CappedAccrualLedgers.newCappedAccrualLedger("code-61", "label-138");
        assertEquals(CappedAccrualLedgerStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        CappedAccrualLedger item = CappedAccrualLedgers.newCappedAccrualLedger("code-61", "label-138");
        try {
            item.moveTo(CappedAccrualLedgerStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedAccrualLedgerStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CappedAccrualLedger item = CappedAccrualLedgers.newCappedAccrualLedger("code-61", "label-138");
        item.setStatus(CappedAccrualLedgerStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedAccrualLedgerStatus.DRAFT), "move");
    }
}
