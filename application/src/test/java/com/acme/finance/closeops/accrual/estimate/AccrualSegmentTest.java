package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualSegmentTest {
    @Test
    void startsInCreated() {
        AccrualSegment item = AccrualSegments.newAccrualSegment("code-964", "name-55");
        assertEquals(AccrualSegmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        AccrualSegment item = AccrualSegments.newAccrualSegment("code-964", "name-55");
        try {
            item.moveTo(AccrualSegmentStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualSegmentStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AccrualSegment item = AccrualSegments.newAccrualSegment("code-964", "name-55");
        item.setStatus(AccrualSegmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualSegmentStatus.CREATED), "move");
    }
}
