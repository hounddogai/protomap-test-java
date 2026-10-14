package com.acme.finance.spendctl.spendlimit.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitSlotTest {
    @Test
    void startsInPlanned() {
        SpendLimitSlot item = SpendLimitSlots.newSpendLimitSlot("code-336", "label-454");
        assertEquals(SpendLimitSlotStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        SpendLimitSlot item = SpendLimitSlots.newSpendLimitSlot("code-336", "label-454");
        try {
            item.moveTo(SpendLimitSlotStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SpendLimitSlotStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        SpendLimitSlot item = SpendLimitSlots.newSpendLimitSlot("code-336", "label-454");
        item.setStatus(SpendLimitSlotStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SpendLimitSlotStatus.PLANNED), "move");
    }
}
