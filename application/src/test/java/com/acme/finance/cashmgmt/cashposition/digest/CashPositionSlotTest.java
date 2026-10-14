package com.acme.finance.cashmgmt.cashposition.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionSlotTest {
    @Test
    void startsInProposed() {
        CashPositionSlot item = CashPositionSlots.newCashPositionSlot("code-257", "title-36");
        assertEquals(CashPositionSlotStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        CashPositionSlot item = CashPositionSlots.newCashPositionSlot("code-257", "title-36");
        try {
            item.moveTo(CashPositionSlotStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionSlotStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CashPositionSlot item = CashPositionSlots.newCashPositionSlot("code-257", "title-36");
        item.setStatus(CashPositionSlotStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionSlotStatus.PROPOSED), "move");
    }
}
