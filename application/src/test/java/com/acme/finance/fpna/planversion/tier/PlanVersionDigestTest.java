package com.acme.finance.fpna.planversion.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionDigestTest {
    @Test
    void startsInOpen() {
        PlanVersionDigest item = PlanVersionDigests.newPlanVersionDigest("code-551", "title-667");
        assertEquals(PlanVersionDigestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        PlanVersionDigest item = PlanVersionDigests.newPlanVersionDigest("code-551", "title-667");
        try {
            item.moveTo(PlanVersionDigestStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionDigestStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PlanVersionDigest item = PlanVersionDigests.newPlanVersionDigest("code-551", "title-667");
        item.setStatus(PlanVersionDigestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionDigestStatus.OPEN), "move");
    }
}
