package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedCreditLineSegmentTest {
    @Test
    void startsInNew() {
        WeightedCreditLineSegment item = WeightedCreditLineSegments.newWeightedCreditLineSegment("code-321", "title-559");
        assertEquals(WeightedCreditLineSegmentStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        WeightedCreditLineSegment item = WeightedCreditLineSegments.newWeightedCreditLineSegment("code-321", "title-559");
        try {
            item.moveTo(WeightedCreditLineSegmentStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedCreditLineSegmentStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        WeightedCreditLineSegment item = WeightedCreditLineSegments.newWeightedCreditLineSegment("code-321", "title-559");
        item.setStatus(WeightedCreditLineSegmentStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedCreditLineSegmentStatus.NEW), "move");
    }
}
