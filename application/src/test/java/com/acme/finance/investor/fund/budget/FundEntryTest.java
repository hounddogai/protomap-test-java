package com.acme.finance.investor.fund.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundEntryTest {
    @Test
    void startsInPlanned() {
        FundEntry item = FundEntries.newFundEntry("code-965", "name-795");
        assertEquals(FundEntryStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        FundEntry item = FundEntries.newFundEntry("code-965", "name-795");
        try {
            item.moveTo(FundEntryStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundEntryStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        FundEntry item = FundEntries.newFundEntry("code-965", "name-795");
        item.setStatus(FundEntryStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundEntryStatus.PLANNED), "move");
    }
}
