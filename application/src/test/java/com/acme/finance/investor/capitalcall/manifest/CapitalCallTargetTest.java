package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallTargetTest {
    @Test
    void startsInNew() {
        CapitalCallTarget item = CapitalCallTargets.newCapitalCallTarget("code-348", "name-545");
        assertEquals(CapitalCallTargetStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        CapitalCallTarget item = CapitalCallTargets.newCapitalCallTarget("code-348", "name-545");
        try {
            item.moveTo(CapitalCallTargetStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CapitalCallTargetStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CapitalCallTarget item = CapitalCallTargets.newCapitalCallTarget("code-348", "name-545");
        item.setStatus(CapitalCallTargetStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CapitalCallTargetStatus.NEW), "move");
    }
}
