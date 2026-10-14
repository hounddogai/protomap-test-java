package com.acme.finance.closeops.consolidation.consolidationtarget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictConsolidationTargetTest {
    @Test
    void startsInDraft() {
        StrictConsolidationTarget item = StrictConsolidationTargets.newStrictConsolidationTarget("code-131", "name-22");
        assertEquals(StrictConsolidationTargetStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        StrictConsolidationTarget item = StrictConsolidationTargets.newStrictConsolidationTarget("code-131", "name-22");
        try {
            item.moveTo(StrictConsolidationTargetStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictConsolidationTargetStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        StrictConsolidationTarget item = StrictConsolidationTargets.newStrictConsolidationTarget("code-131", "name-22");
        item.setStatus(StrictConsolidationTargetStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictConsolidationTargetStatus.DRAFT), "move");
    }
}
