package com.acme.finance.fpna.variance.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientVarianceAssignmentTest {
    @Test
    void startsInNew() {
        LenientVarianceAssignment item = LenientVarianceAssignments.newLenientVarianceAssignment("code-94", "label-681");
        assertEquals(LenientVarianceAssignmentStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        LenientVarianceAssignment item = LenientVarianceAssignments.newLenientVarianceAssignment("code-94", "label-681");
        try {
            item.moveTo(LenientVarianceAssignmentStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientVarianceAssignmentStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LenientVarianceAssignment item = LenientVarianceAssignments.newLenientVarianceAssignment("code-94", "label-681");
        item.setStatus(LenientVarianceAssignmentStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientVarianceAssignmentStatus.NEW), "move");
    }
}
