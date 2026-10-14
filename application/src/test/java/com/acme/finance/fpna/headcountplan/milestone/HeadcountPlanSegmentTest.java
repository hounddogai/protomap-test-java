package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanSegmentTest {
    @Test
    void startsInIdle() {
        HeadcountPlanSegment item = HeadcountPlanSegments.newHeadcountPlanSegment("code-702", "name-49");
        assertEquals(HeadcountPlanSegmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        HeadcountPlanSegment item = HeadcountPlanSegments.newHeadcountPlanSegment("code-702", "name-49");
        try {
            item.moveTo(HeadcountPlanSegmentStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanSegmentStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        HeadcountPlanSegment item = HeadcountPlanSegments.newHeadcountPlanSegment("code-702", "name-49");
        item.setStatus(HeadcountPlanSegmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanSegmentStatus.IDLE), "move");
    }
}
