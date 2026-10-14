package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionRecordTest {
    @Test
    void startsInDraft() {
        CashPositionRecord item = CashPositionRecords.newCashPositionRecord("code-812", "name-527");
        assertEquals(CashPositionRecordStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        CashPositionRecord item = CashPositionRecords.newCashPositionRecord("code-812", "name-527");
        try {
            item.moveTo(CashPositionRecordStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionRecordStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CashPositionRecord item = CashPositionRecords.newCashPositionRecord("code-812", "name-527");
        item.setStatus(CashPositionRecordStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionRecordStatus.DRAFT), "move");
    }
}
