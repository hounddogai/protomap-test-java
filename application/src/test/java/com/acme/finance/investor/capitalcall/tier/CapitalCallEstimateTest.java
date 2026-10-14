package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallEstimateTest {
    @Test
    void startsInOpen() {
        CapitalCallEstimate item = CapitalCallEstimates.newCapitalCallEstimate("code-801", "label-591");
        assertEquals(CapitalCallEstimateStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        CapitalCallEstimate item = CapitalCallEstimates.newCapitalCallEstimate("code-801", "label-591");
        try {
            item.moveTo(CapitalCallEstimateStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CapitalCallEstimateStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CapitalCallEstimate item = CapitalCallEstimates.newCapitalCallEstimate("code-801", "label-591");
        item.setStatus(CapitalCallEstimateStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CapitalCallEstimateStatus.OPEN), "move");
    }
}
