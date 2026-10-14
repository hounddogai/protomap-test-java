package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallMappingTest {
    @Test
    void startsInNew() {
        CapitalCallMapping item = CapitalCallMappings.newCapitalCallMapping("code-87", "title-449");
        assertEquals(CapitalCallMappingStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        CapitalCallMapping item = CapitalCallMappings.newCapitalCallMapping("code-87", "title-449");
        try {
            item.moveTo(CapitalCallMappingStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CapitalCallMappingStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CapitalCallMapping item = CapitalCallMappings.newCapitalCallMapping("code-87", "title-449");
        item.setStatus(CapitalCallMappingStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CapitalCallMappingStatus.NEW), "move");
    }
}
