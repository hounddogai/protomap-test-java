package com.acme.finance.credit.collateral.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCollateralSegmentTest {
    @Test
    void startsInDraft() {
        BatchedCollateralSegment item = BatchedCollateralSegments.newBatchedCollateralSegment("code-802", "name-824");
        assertEquals(BatchedCollateralSegmentStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        BatchedCollateralSegment item = BatchedCollateralSegments.newBatchedCollateralSegment("code-802", "name-824");
        try {
            item.moveTo(BatchedCollateralSegmentStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedCollateralSegmentStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        BatchedCollateralSegment item = BatchedCollateralSegments.newBatchedCollateralSegment("code-802", "name-824");
        item.setStatus(BatchedCollateralSegmentStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedCollateralSegmentStatus.DRAFT), "move");
    }
}
