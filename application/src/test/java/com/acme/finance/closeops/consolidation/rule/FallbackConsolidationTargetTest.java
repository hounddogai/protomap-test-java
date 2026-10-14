package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackConsolidationTargetTest {
    @Test
    void startsInRequested() {
        FallbackConsolidationTarget item = FallbackConsolidationTargets.newFallbackConsolidationTarget("code-497", "title-928");
        assertEquals(FallbackConsolidationTargetStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        FallbackConsolidationTarget item = FallbackConsolidationTargets.newFallbackConsolidationTarget("code-497", "title-928");
        try {
            item.moveTo(FallbackConsolidationTargetStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackConsolidationTargetStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        FallbackConsolidationTarget item = FallbackConsolidationTargets.newFallbackConsolidationTarget("code-497", "title-928");
        item.setStatus(FallbackConsolidationTargetStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackConsolidationTargetStatus.REQUESTED), "move");
    }
}
