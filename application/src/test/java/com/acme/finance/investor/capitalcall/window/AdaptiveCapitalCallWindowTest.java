package com.acme.finance.investor.capitalcall.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveCapitalCallWindowTest {
    @Test
    void startsInDraft() {
        AdaptiveCapitalCallWindow item = AdaptiveCapitalCallWindows.newAdaptiveCapitalCallWindow("code-205", "title-2");
        assertEquals(AdaptiveCapitalCallWindowStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        AdaptiveCapitalCallWindow item = AdaptiveCapitalCallWindows.newAdaptiveCapitalCallWindow("code-205", "title-2");
        try {
            item.moveTo(AdaptiveCapitalCallWindowStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveCapitalCallWindowStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        AdaptiveCapitalCallWindow item = AdaptiveCapitalCallWindows.newAdaptiveCapitalCallWindow("code-205", "title-2");
        item.setStatus(AdaptiveCapitalCallWindowStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveCapitalCallWindowStatus.DRAFT), "move");
    }
}
