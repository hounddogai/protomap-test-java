package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionSegmentTest {
    @Test
    void startsInOpen() {
        CashPositionSegment item = CashPositionSegments.newCashPositionSegment("code-552", "title-762");
        assertEquals(CashPositionSegmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        CashPositionSegment item = CashPositionSegments.newCashPositionSegment("code-552", "title-762");
        try {
            item.moveTo(CashPositionSegmentStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionSegmentStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CashPositionSegment item = CashPositionSegments.newCashPositionSegment("code-552", "title-762");
        item.setStatus(CashPositionSegmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionSegmentStatus.OPEN), "move");
    }
}
