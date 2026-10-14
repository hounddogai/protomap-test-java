package com.acme.finance.fpna.headcountplan.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanSummaryTest {
    @Test
    void startsInNew() {
        HeadcountPlanSummary item = HeadcountPlanSummaries.newHeadcountPlanSummary("code-820", "title-897");
        assertEquals(HeadcountPlanSummaryStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        HeadcountPlanSummary item = HeadcountPlanSummaries.newHeadcountPlanSummary("code-820", "title-897");
        try {
            item.moveTo(HeadcountPlanSummaryStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanSummaryStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        HeadcountPlanSummary item = HeadcountPlanSummaries.newHeadcountPlanSummary("code-820", "title-897");
        item.setStatus(HeadcountPlanSummaryStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanSummaryStatus.NEW), "move");
    }
}
