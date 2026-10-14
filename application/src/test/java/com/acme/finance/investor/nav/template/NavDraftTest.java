package com.acme.finance.investor.nav.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavDraftTest {
    @Test
    void startsInIdle() {
        NavDraft item = NavDrafts.newNavDraft("code-515", "label-685");
        assertEquals(NavDraftStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        NavDraft item = NavDrafts.newNavDraft("code-515", "label-685");
        try {
            item.moveTo(NavDraftStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavDraftStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        NavDraft item = NavDrafts.newNavDraft("code-515", "label-685");
        item.setStatus(NavDraftStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavDraftStatus.IDLE), "move");
    }
}
