package com.acme.finance.cashmgmt.liquidity.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledLiquidityProfileTest {
    @Test
    void startsInNew() {
        ScheduledLiquidityProfile item = ScheduledLiquidityProfiles.newScheduledLiquidityProfile("code-586", "name-954");
        assertEquals(ScheduledLiquidityProfileStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ScheduledLiquidityProfile item = ScheduledLiquidityProfiles.newScheduledLiquidityProfile("code-586", "name-954");
        try {
            item.moveTo(ScheduledLiquidityProfileStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledLiquidityProfileStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ScheduledLiquidityProfile item = ScheduledLiquidityProfiles.newScheduledLiquidityProfile("code-586", "name-954");
        item.setStatus(ScheduledLiquidityProfileStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledLiquidityProfileStatus.NEW), "move");
    }
}
