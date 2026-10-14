package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedBillingSegmentTest {
    @Test
    void startsInDraft() {
        WeightedBillingSegment item = WeightedBillingSegments.newWeightedBillingSegment("code-98", "label-501");
        assertEquals(WeightedBillingSegmentStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        WeightedBillingSegment item = WeightedBillingSegments.newWeightedBillingSegment("code-98", "label-501");
        try {
            item.moveTo(WeightedBillingSegmentStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedBillingSegmentStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        WeightedBillingSegment item = WeightedBillingSegments.newWeightedBillingSegment("code-98", "label-501");
        item.setStatus(WeightedBillingSegmentStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedBillingSegmentStatus.DRAFT), "move");
    }
}
