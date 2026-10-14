package com.acme.finance.credit.limitbreach.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictLimitBreachEstimateTest {
    @Test
    void startsInOpen() {
        StrictLimitBreachEstimate item = StrictLimitBreachEstimates.newStrictLimitBreachEstimate("code-196", "title-46");
        assertEquals(StrictLimitBreachEstimateStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        StrictLimitBreachEstimate item = StrictLimitBreachEstimates.newStrictLimitBreachEstimate("code-196", "title-46");
        try {
            item.moveTo(StrictLimitBreachEstimateStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictLimitBreachEstimateStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        StrictLimitBreachEstimate item = StrictLimitBreachEstimates.newStrictLimitBreachEstimate("code-196", "title-46");
        item.setStatus(StrictLimitBreachEstimateStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictLimitBreachEstimateStatus.OPEN), "move");
    }
}
