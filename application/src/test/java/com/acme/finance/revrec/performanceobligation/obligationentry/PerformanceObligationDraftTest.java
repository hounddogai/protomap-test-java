package com.acme.finance.revrec.performanceobligation.obligationentry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationDraftTest {
    @Test
    void startsInNew() {
        PerformanceObligationDraft item = PerformanceObligationDrafts.newPerformanceObligationDraft("code-208", "name-71");
        assertEquals(PerformanceObligationDraftStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        PerformanceObligationDraft item = PerformanceObligationDrafts.newPerformanceObligationDraft("code-208", "name-71");
        try {
            item.moveTo(PerformanceObligationDraftStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PerformanceObligationDraftStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PerformanceObligationDraft item = PerformanceObligationDrafts.newPerformanceObligationDraft("code-208", "name-71");
        item.setStatus(PerformanceObligationDraftStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PerformanceObligationDraftStatus.NEW), "move");
    }
}
