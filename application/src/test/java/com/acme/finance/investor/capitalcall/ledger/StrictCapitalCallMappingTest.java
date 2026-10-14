package com.acme.finance.investor.capitalcall.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictCapitalCallMappingTest {
    @Test
    void startsInPlanned() {
        StrictCapitalCallMapping item = StrictCapitalCallMappings.newStrictCapitalCallMapping("code-567", "label-173");
        assertEquals(StrictCapitalCallMappingStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        StrictCapitalCallMapping item = StrictCapitalCallMappings.newStrictCapitalCallMapping("code-567", "label-173");
        try {
            item.moveTo(StrictCapitalCallMappingStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictCapitalCallMappingStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        StrictCapitalCallMapping item = StrictCapitalCallMappings.newStrictCapitalCallMapping("code-567", "label-173");
        item.setStatus(StrictCapitalCallMappingStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictCapitalCallMappingStatus.PLANNED), "move");
    }
}
