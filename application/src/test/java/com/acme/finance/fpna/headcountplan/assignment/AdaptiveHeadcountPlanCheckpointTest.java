package com.acme.finance.fpna.headcountplan.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveHeadcountPlanCheckpointTest {
    @Test
    void startsInCreated() {
        AdaptiveHeadcountPlanCheckpoint item = AdaptiveHeadcountPlanCheckpoints.newAdaptiveHeadcountPlanCheckpoint("code-194", "title-941");
        assertEquals(AdaptiveHeadcountPlanCheckpointStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        AdaptiveHeadcountPlanCheckpoint item = AdaptiveHeadcountPlanCheckpoints.newAdaptiveHeadcountPlanCheckpoint("code-194", "title-941");
        try {
            item.moveTo(AdaptiveHeadcountPlanCheckpointStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveHeadcountPlanCheckpointStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AdaptiveHeadcountPlanCheckpoint item = AdaptiveHeadcountPlanCheckpoints.newAdaptiveHeadcountPlanCheckpoint("code-194", "title-941");
        item.setStatus(AdaptiveHeadcountPlanCheckpointStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveHeadcountPlanCheckpointStatus.CREATED), "move");
    }
}
