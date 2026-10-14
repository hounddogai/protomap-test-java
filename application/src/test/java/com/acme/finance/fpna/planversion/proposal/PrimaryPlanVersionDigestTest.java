package com.acme.finance.fpna.planversion.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryPlanVersionDigestTest {
    @Test
    void startsInPlanned() {
        PrimaryPlanVersionDigest item = PrimaryPlanVersionDigests.newPrimaryPlanVersionDigest("code-742", "label-48");
        assertEquals(PrimaryPlanVersionDigestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        PrimaryPlanVersionDigest item = PrimaryPlanVersionDigests.newPrimaryPlanVersionDigest("code-742", "label-48");
        try {
            item.moveTo(PrimaryPlanVersionDigestStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryPlanVersionDigestStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PrimaryPlanVersionDigest item = PrimaryPlanVersionDigests.newPrimaryPlanVersionDigest("code-742", "label-48");
        item.setStatus(PrimaryPlanVersionDigestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryPlanVersionDigestStatus.PLANNED), "move");
    }
}
