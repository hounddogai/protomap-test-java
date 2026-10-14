package com.acme.finance.fpna.planversion.versionrollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyPlanVersionRollupTest {
    @Test
    void startsInOpen() {
        LegacyPlanVersionRollup item = LegacyPlanVersionRollups.newLegacyPlanVersionRollup("code-188", "name-296");
        assertEquals(LegacyPlanVersionRollupStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        LegacyPlanVersionRollup item = LegacyPlanVersionRollups.newLegacyPlanVersionRollup("code-188", "name-296");
        try {
            item.moveTo(LegacyPlanVersionRollupStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyPlanVersionRollupStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LegacyPlanVersionRollup item = LegacyPlanVersionRollups.newLegacyPlanVersionRollup("code-188", "name-296");
        item.setStatus(LegacyPlanVersionRollupStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyPlanVersionRollupStatus.OPEN), "move");
    }
}
