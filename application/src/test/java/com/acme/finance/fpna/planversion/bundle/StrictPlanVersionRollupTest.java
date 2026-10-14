package com.acme.finance.fpna.planversion.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPlanVersionRollupTest {
    @Test
    void startsInOpen() {
        StrictPlanVersionRollup item = StrictPlanVersionRollups.newStrictPlanVersionRollup("code-709", "label-575");
        assertEquals(StrictPlanVersionRollupStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        StrictPlanVersionRollup item = StrictPlanVersionRollups.newStrictPlanVersionRollup("code-709", "label-575");
        try {
            item.moveTo(StrictPlanVersionRollupStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictPlanVersionRollupStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        StrictPlanVersionRollup item = StrictPlanVersionRollups.newStrictPlanVersionRollup("code-709", "label-575");
        item.setStatus(StrictPlanVersionRollupStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictPlanVersionRollupStatus.OPEN), "move");
    }
}
