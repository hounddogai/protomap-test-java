package com.acme.finance.closeops.accrual.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredAccrualSegmentTest {
    @Test
    void startsInNew() {
        TieredAccrualSegment item = TieredAccrualSegments.newTieredAccrualSegment("code-658", "title-18");
        assertEquals(TieredAccrualSegmentStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        TieredAccrualSegment item = TieredAccrualSegments.newTieredAccrualSegment("code-658", "title-18");
        try {
            item.moveTo(TieredAccrualSegmentStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredAccrualSegmentStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TieredAccrualSegment item = TieredAccrualSegments.newTieredAccrualSegment("code-658", "title-18");
        item.setStatus(TieredAccrualSegmentStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredAccrualSegmentStatus.NEW), "move");
    }
}
