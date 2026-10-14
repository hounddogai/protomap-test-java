package com.acme.finance.cashmgmt.cashposition.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionBaselineTest {
    @Test
    void startsInDraft() {
        CashPositionBaseline item = CashPositionBaselines.newCashPositionBaseline("code-912", "name-954");
        assertEquals(CashPositionBaselineStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        CashPositionBaseline item = CashPositionBaselines.newCashPositionBaseline("code-912", "name-954");
        try {
            item.moveTo(CashPositionBaselineStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionBaselineStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CashPositionBaseline item = CashPositionBaselines.newCashPositionBaseline("code-912", "name-954");
        item.setStatus(CashPositionBaselineStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionBaselineStatus.DRAFT), "move");
    }
}
