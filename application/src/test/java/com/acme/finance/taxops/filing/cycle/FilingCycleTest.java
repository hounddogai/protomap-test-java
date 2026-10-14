package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingCycleTest {
    @Test
    void startsInDraft() {
        FilingCycle item = FilingCycles.newFilingCycle("code-207", "label-17");
        assertEquals(FilingCycleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        FilingCycle item = FilingCycles.newFilingCycle("code-207", "label-17");
        try {
            item.moveTo(FilingCycleStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingCycleStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        FilingCycle item = FilingCycles.newFilingCycle("code-207", "label-17");
        item.setStatus(FilingCycleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingCycleStatus.DRAFT), "move");
    }
}
