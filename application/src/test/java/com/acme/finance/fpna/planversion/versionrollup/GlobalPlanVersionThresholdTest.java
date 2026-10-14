package com.acme.finance.fpna.planversion.versionrollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPlanVersionThresholdTest {
    @Test
    void startsInOpen() {
        GlobalPlanVersionThreshold item = GlobalPlanVersionThresholds.newGlobalPlanVersionThreshold("code-394", "title-237");
        assertEquals(GlobalPlanVersionThresholdStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        GlobalPlanVersionThreshold item = GlobalPlanVersionThresholds.newGlobalPlanVersionThreshold("code-394", "title-237");
        try {
            item.moveTo(GlobalPlanVersionThresholdStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalPlanVersionThresholdStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        GlobalPlanVersionThreshold item = GlobalPlanVersionThresholds.newGlobalPlanVersionThreshold("code-394", "title-237");
        item.setStatus(GlobalPlanVersionThresholdStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalPlanVersionThresholdStatus.OPEN), "move");
    }
}
