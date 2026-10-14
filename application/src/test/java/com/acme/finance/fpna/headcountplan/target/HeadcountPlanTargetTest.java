package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanTargetTest {
    @Test
    void startsInCreated() {
        HeadcountPlanTarget item = HeadcountPlanTargets.newHeadcountPlanTarget("code-410", "title-96");
        assertEquals(HeadcountPlanTargetStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        HeadcountPlanTarget item = HeadcountPlanTargets.newHeadcountPlanTarget("code-410", "title-96");
        try {
            item.moveTo(HeadcountPlanTargetStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanTargetStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        HeadcountPlanTarget item = HeadcountPlanTargets.newHeadcountPlanTarget("code-410", "title-96");
        item.setStatus(HeadcountPlanTargetStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanTargetStatus.CREATED), "move");
    }
}
