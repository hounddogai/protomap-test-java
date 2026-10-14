package com.acme.finance.fpna.variance.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientVarianceMilestoneTest {
    @Test
    void startsInRequested() {
        LenientVarianceMilestone item = LenientVarianceMilestones.newLenientVarianceMilestone("code-843", "label-947");
        assertEquals(LenientVarianceMilestoneStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        LenientVarianceMilestone item = LenientVarianceMilestones.newLenientVarianceMilestone("code-843", "label-947");
        try {
            item.moveTo(LenientVarianceMilestoneStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientVarianceMilestoneStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LenientVarianceMilestone item = LenientVarianceMilestones.newLenientVarianceMilestone("code-843", "label-947");
        item.setStatus(LenientVarianceMilestoneStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientVarianceMilestoneStatus.REQUESTED), "move");
    }
}
