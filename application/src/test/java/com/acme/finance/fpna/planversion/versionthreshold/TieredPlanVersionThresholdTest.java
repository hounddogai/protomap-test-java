package com.acme.finance.fpna.planversion.versionthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPlanVersionThresholdTest {
    @Test
    void startsInProposed() {
        TieredPlanVersionThreshold item = TieredPlanVersionThresholds.newTieredPlanVersionThreshold("code-783", "title-113");
        assertEquals(TieredPlanVersionThresholdStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        TieredPlanVersionThreshold item = TieredPlanVersionThresholds.newTieredPlanVersionThreshold("code-783", "title-113");
        try {
            item.moveTo(TieredPlanVersionThresholdStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredPlanVersionThresholdStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        TieredPlanVersionThreshold item = TieredPlanVersionThresholds.newTieredPlanVersionThreshold("code-783", "title-113");
        item.setStatus(TieredPlanVersionThresholdStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredPlanVersionThresholdStatus.PROPOSED), "move");
    }
}
