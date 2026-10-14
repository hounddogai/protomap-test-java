package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverEstimateTest {
    @Test
    void startsInOpen() {
        DriverEstimate item = DriverEstimates.newDriverEstimate("code-287", "label-499");
        assertEquals(DriverEstimateStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        DriverEstimate item = DriverEstimates.newDriverEstimate("code-287", "label-499");
        try {
            item.moveTo(DriverEstimateStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverEstimateStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        DriverEstimate item = DriverEstimates.newDriverEstimate("code-287", "label-499");
        item.setStatus(DriverEstimateStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverEstimateStatus.OPEN), "move");
    }
}
