package com.acme.finance.fpna.variance.variancethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultVarianceTargetTest {
    @Test
    void startsInPlanned() {
        DefaultVarianceTarget item = DefaultVarianceTargets.newDefaultVarianceTarget("code-293", "name-866");
        assertEquals(DefaultVarianceTargetStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        DefaultVarianceTarget item = DefaultVarianceTargets.newDefaultVarianceTarget("code-293", "name-866");
        try {
            item.moveTo(DefaultVarianceTargetStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultVarianceTargetStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        DefaultVarianceTarget item = DefaultVarianceTargets.newDefaultVarianceTarget("code-293", "name-866");
        item.setStatus(DefaultVarianceTargetStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultVarianceTargetStatus.PLANNED), "move");
    }
}
