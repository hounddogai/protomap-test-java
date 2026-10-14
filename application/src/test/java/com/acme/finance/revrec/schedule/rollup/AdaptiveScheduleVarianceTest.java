package com.acme.finance.revrec.schedule.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveScheduleVarianceTest {
    @Test
    void startsInProposed() {
        AdaptiveScheduleVariance item = AdaptiveScheduleVariances.newAdaptiveScheduleVariance("code-859", "label-846");
        assertEquals(AdaptiveScheduleVarianceStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        AdaptiveScheduleVariance item = AdaptiveScheduleVariances.newAdaptiveScheduleVariance("code-859", "label-846");
        try {
            item.moveTo(AdaptiveScheduleVarianceStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveScheduleVarianceStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AdaptiveScheduleVariance item = AdaptiveScheduleVariances.newAdaptiveScheduleVariance("code-859", "label-846");
        item.setStatus(AdaptiveScheduleVarianceStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveScheduleVarianceStatus.PROPOSED), "move");
    }
}
