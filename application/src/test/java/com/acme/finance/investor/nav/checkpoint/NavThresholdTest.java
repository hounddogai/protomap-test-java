package com.acme.finance.investor.nav.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavThresholdTest {
    @Test
    void startsInDraft() {
        NavThreshold item = NavThresholds.newNavThreshold("code-603", "title-669");
        assertEquals(NavThresholdStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        NavThreshold item = NavThresholds.newNavThreshold("code-603", "title-669");
        try {
            item.moveTo(NavThresholdStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavThresholdStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        NavThreshold item = NavThresholds.newNavThreshold("code-603", "title-669");
        item.setStatus(NavThresholdStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavThresholdStatus.DRAFT), "move");
    }
}
