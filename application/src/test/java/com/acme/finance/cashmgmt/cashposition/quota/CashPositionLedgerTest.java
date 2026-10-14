package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionLedgerTest {
    @Test
    void startsInDraft() {
        CashPositionLedger item = CashPositionLedgers.newCashPositionLedger("code-72", "title-865");
        assertEquals(CashPositionLedgerStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        CashPositionLedger item = CashPositionLedgers.newCashPositionLedger("code-72", "title-865");
        try {
            item.moveTo(CashPositionLedgerStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionLedgerStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CashPositionLedger item = CashPositionLedgers.newCashPositionLedger("code-72", "title-865");
        item.setStatus(CashPositionLedgerStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionLedgerStatus.DRAFT), "move");
    }
}
