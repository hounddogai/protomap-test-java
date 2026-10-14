package com.acme.finance.closeops.consolidation.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveConsolidationTargetTest {
    @Test
    void startsInPlanned() {
        AdaptiveConsolidationTarget item = AdaptiveConsolidationTargets.newAdaptiveConsolidationTarget("code-472", "name-41");
        assertEquals(AdaptiveConsolidationTargetStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        AdaptiveConsolidationTarget item = AdaptiveConsolidationTargets.newAdaptiveConsolidationTarget("code-472", "name-41");
        try {
            item.moveTo(AdaptiveConsolidationTargetStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveConsolidationTargetStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AdaptiveConsolidationTarget item = AdaptiveConsolidationTargets.newAdaptiveConsolidationTarget("code-472", "name-41");
        item.setStatus(AdaptiveConsolidationTargetStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveConsolidationTargetStatus.PLANNED), "move");
    }
}
