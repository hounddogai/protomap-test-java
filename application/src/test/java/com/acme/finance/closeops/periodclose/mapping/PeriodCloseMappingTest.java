package com.acme.finance.closeops.periodclose.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseMappingTest {
    @Test
    void startsInDraft() {
        PeriodCloseMapping item = PeriodCloseMappings.newPeriodCloseMapping("code-518", "name-406");
        assertEquals(PeriodCloseMappingStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        PeriodCloseMapping item = PeriodCloseMappings.newPeriodCloseMapping("code-518", "name-406");
        try {
            item.moveTo(PeriodCloseMappingStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseMappingStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PeriodCloseMapping item = PeriodCloseMappings.newPeriodCloseMapping("code-518", "name-406");
        item.setStatus(PeriodCloseMappingStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseMappingStatus.DRAFT), "move");
    }
}
