package com.acme.finance.closeops.consolidation.consolidationrule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryConsolidationDraftTest {
    @Test
    void startsInIdle() {
        PrimaryConsolidationDraft item = PrimaryConsolidationDrafts.newPrimaryConsolidationDraft("code-618", "label-492");
        assertEquals(PrimaryConsolidationDraftStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        PrimaryConsolidationDraft item = PrimaryConsolidationDrafts.newPrimaryConsolidationDraft("code-618", "label-492");
        try {
            item.moveTo(PrimaryConsolidationDraftStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryConsolidationDraftStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PrimaryConsolidationDraft item = PrimaryConsolidationDrafts.newPrimaryConsolidationDraft("code-618", "label-492");
        item.setStatus(PrimaryConsolidationDraftStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryConsolidationDraftStatus.IDLE), "move");
    }
}
