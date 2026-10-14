package com.acme.finance.cashmgmt.cashposition.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionEntryTest {
    @Test
    void startsInRequested() {
        CashPositionEntry item = CashPositionEntries.newCashPositionEntry("code-155", "label-876");
        assertEquals(CashPositionEntryStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        CashPositionEntry item = CashPositionEntries.newCashPositionEntry("code-155", "label-876");
        try {
            item.moveTo(CashPositionEntryStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionEntryStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CashPositionEntry item = CashPositionEntries.newCashPositionEntry("code-155", "label-876");
        item.setStatus(CashPositionEntryStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionEntryStatus.REQUESTED), "move");
    }
}
