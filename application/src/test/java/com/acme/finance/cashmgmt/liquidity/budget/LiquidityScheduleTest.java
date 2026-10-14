package com.acme.finance.cashmgmt.liquidity.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityScheduleTest {
    @Test
    void startsInRequested() {
        LiquiditySchedule item = LiquiditySchedules.newLiquiditySchedule("code-866", "name-182");
        assertEquals(LiquidityScheduleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        LiquiditySchedule item = LiquiditySchedules.newLiquiditySchedule("code-866", "name-182");
        try {
            item.moveTo(LiquidityScheduleStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityScheduleStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LiquiditySchedule item = LiquiditySchedules.newLiquiditySchedule("code-866", "name-182");
        item.setStatus(LiquidityScheduleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityScheduleStatus.REQUESTED), "move");
    }
}
