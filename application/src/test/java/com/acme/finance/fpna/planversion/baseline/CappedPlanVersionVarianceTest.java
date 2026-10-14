package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedPlanVersionVarianceTest {
    @Test
    void startsInOpen() {
        CappedPlanVersionVariance item = CappedPlanVersionVariances.newCappedPlanVersionVariance("code-13", "label-877");
        assertEquals(CappedPlanVersionVarianceStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        CappedPlanVersionVariance item = CappedPlanVersionVariances.newCappedPlanVersionVariance("code-13", "label-877");
        try {
            item.moveTo(CappedPlanVersionVarianceStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedPlanVersionVarianceStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CappedPlanVersionVariance item = CappedPlanVersionVariances.newCappedPlanVersionVariance("code-13", "label-877");
        item.setStatus(CappedPlanVersionVarianceStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedPlanVersionVarianceStatus.OPEN), "move");
    }
}
