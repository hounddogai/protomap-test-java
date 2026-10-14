package com.acme.finance.investor.allocation.allocationvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryAllocationVarianceTest {
    @Test
    void startsInOpen() {
        PrimaryAllocationVariance item = PrimaryAllocationVariances.newPrimaryAllocationVariance("code-915", "name-588");
        assertEquals(PrimaryAllocationVarianceStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        PrimaryAllocationVariance item = PrimaryAllocationVariances.newPrimaryAllocationVariance("code-915", "name-588");
        try {
            item.moveTo(PrimaryAllocationVarianceStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryAllocationVarianceStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PrimaryAllocationVariance item = PrimaryAllocationVariances.newPrimaryAllocationVariance("code-915", "name-588");
        item.setStatus(PrimaryAllocationVarianceStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryAllocationVarianceStatus.OPEN), "move");
    }
}
