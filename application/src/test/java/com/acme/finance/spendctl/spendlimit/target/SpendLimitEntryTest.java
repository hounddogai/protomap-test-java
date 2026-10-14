package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitEntryTest {
    @Test
    void startsInDraft() {
        SpendLimitEntry item = SpendLimitEntries.newSpendLimitEntry("code-101", "label-53");
        assertEquals(SpendLimitEntryStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        SpendLimitEntry item = SpendLimitEntries.newSpendLimitEntry("code-101", "label-53");
        try {
            item.moveTo(SpendLimitEntryStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SpendLimitEntryStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SpendLimitEntry item = SpendLimitEntries.newSpendLimitEntry("code-101", "label-53");
        item.setStatus(SpendLimitEntryStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SpendLimitEntryStatus.DRAFT), "move");
    }
}
