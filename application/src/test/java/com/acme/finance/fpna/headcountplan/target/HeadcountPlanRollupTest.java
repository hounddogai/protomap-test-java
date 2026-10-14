package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanRollupTest {
    @Test
    void startsInDraft() {
        HeadcountPlanRollup item = HeadcountPlanRollups.newHeadcountPlanRollup("code-847", "label-339");
        assertEquals(HeadcountPlanRollupStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        HeadcountPlanRollup item = HeadcountPlanRollups.newHeadcountPlanRollup("code-847", "label-339");
        try {
            item.moveTo(HeadcountPlanRollupStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanRollupStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        HeadcountPlanRollup item = HeadcountPlanRollups.newHeadcountPlanRollup("code-847", "label-339");
        item.setStatus(HeadcountPlanRollupStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanRollupStatus.DRAFT), "move");
    }
}
