package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanGroupTest {
    @Test
    void startsInNew() {
        HeadcountPlanGroup item = HeadcountPlanGroups.newHeadcountPlanGroup("code-429", "label-547");
        assertEquals(HeadcountPlanGroupStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        HeadcountPlanGroup item = HeadcountPlanGroups.newHeadcountPlanGroup("code-429", "label-547");
        try {
            item.moveTo(HeadcountPlanGroupStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanGroupStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        HeadcountPlanGroup item = HeadcountPlanGroups.newHeadcountPlanGroup("code-429", "label-547");
        item.setStatus(HeadcountPlanGroupStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanGroupStatus.NEW), "move");
    }
}
