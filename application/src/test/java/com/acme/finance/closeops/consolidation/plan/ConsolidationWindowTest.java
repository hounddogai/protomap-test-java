package com.acme.finance.closeops.consolidation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationWindowTest {
    @Test
    void startsInCreated() {
        ConsolidationWindow item = ConsolidationWindows.newConsolidationWindow("code-834", "label-22");
        assertEquals(ConsolidationWindowStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ConsolidationWindow item = ConsolidationWindows.newConsolidationWindow("code-834", "label-22");
        try {
            item.moveTo(ConsolidationWindowStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationWindowStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ConsolidationWindow item = ConsolidationWindows.newConsolidationWindow("code-834", "label-22");
        item.setStatus(ConsolidationWindowStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationWindowStatus.CREATED), "move");
    }
}
