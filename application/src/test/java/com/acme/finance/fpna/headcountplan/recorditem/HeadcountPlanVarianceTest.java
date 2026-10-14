package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanVarianceTest {
    @Test
    void startsInDraft() {
        HeadcountPlanVariance item = HeadcountPlanVariances.newHeadcountPlanVariance("code-491", "label-28");
        assertEquals(HeadcountPlanVarianceStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        HeadcountPlanVariance item = HeadcountPlanVariances.newHeadcountPlanVariance("code-491", "label-28");
        try {
            item.moveTo(HeadcountPlanVarianceStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanVarianceStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        HeadcountPlanVariance item = HeadcountPlanVariances.newHeadcountPlanVariance("code-491", "label-28");
        item.setStatus(HeadcountPlanVarianceStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanVarianceStatus.DRAFT), "move");
    }
}
