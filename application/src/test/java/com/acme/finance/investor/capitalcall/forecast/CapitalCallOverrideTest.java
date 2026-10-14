package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallOverrideTest {
    @Test
    void startsInNew() {
        CapitalCallOverride item = CapitalCallOverrides.newCapitalCallOverride("code-837", "title-611");
        assertEquals(CapitalCallOverrideStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        CapitalCallOverride item = CapitalCallOverrides.newCapitalCallOverride("code-837", "title-611");
        try {
            item.moveTo(CapitalCallOverrideStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CapitalCallOverrideStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CapitalCallOverride item = CapitalCallOverrides.newCapitalCallOverride("code-837", "title-611");
        item.setStatus(CapitalCallOverrideStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CapitalCallOverrideStatus.NEW), "move");
    }
}
