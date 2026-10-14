package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedConsolidationTargetTest {
    @Test
    void startsInRequested() {
        BatchedConsolidationTarget item = BatchedConsolidationTargets.newBatchedConsolidationTarget("code-363", "title-277");
        assertEquals(BatchedConsolidationTargetStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        BatchedConsolidationTarget item = BatchedConsolidationTargets.newBatchedConsolidationTarget("code-363", "title-277");
        try {
            item.moveTo(BatchedConsolidationTargetStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedConsolidationTargetStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        BatchedConsolidationTarget item = BatchedConsolidationTargets.newBatchedConsolidationTarget("code-363", "title-277");
        item.setStatus(BatchedConsolidationTargetStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedConsolidationTargetStatus.REQUESTED), "move");
    }
}
