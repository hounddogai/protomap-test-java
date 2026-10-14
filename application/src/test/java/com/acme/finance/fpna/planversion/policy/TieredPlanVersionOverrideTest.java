package com.acme.finance.fpna.planversion.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPlanVersionOverrideTest {
    @Test
    void startsInNew() {
        TieredPlanVersionOverride item = TieredPlanVersionOverrides.newTieredPlanVersionOverride("code-246", "title-301");
        assertEquals(TieredPlanVersionOverrideStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        TieredPlanVersionOverride item = TieredPlanVersionOverrides.newTieredPlanVersionOverride("code-246", "title-301");
        try {
            item.moveTo(TieredPlanVersionOverrideStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredPlanVersionOverrideStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TieredPlanVersionOverride item = TieredPlanVersionOverrides.newTieredPlanVersionOverride("code-246", "title-301");
        item.setStatus(TieredPlanVersionOverrideStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredPlanVersionOverrideStatus.NEW), "move");
    }
}
