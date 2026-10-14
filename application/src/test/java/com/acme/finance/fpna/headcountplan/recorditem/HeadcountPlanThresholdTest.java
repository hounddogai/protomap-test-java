package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanThresholdTest {
    @Test
    void startsInOpen() {
        HeadcountPlanThreshold item = HeadcountPlanThresholds.newHeadcountPlanThreshold("code-537", "label-134");
        assertEquals(HeadcountPlanThresholdStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        HeadcountPlanThreshold item = HeadcountPlanThresholds.newHeadcountPlanThreshold("code-537", "label-134");
        try {
            item.moveTo(HeadcountPlanThresholdStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanThresholdStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        HeadcountPlanThreshold item = HeadcountPlanThresholds.newHeadcountPlanThreshold("code-537", "label-134");
        item.setStatus(HeadcountPlanThresholdStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanThresholdStatus.OPEN), "move");
    }
}
