package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualLiquidityScheduleTest {
    @Test
    void startsInCreated() {
        ManualLiquiditySchedule item = ManualLiquiditySchedules.newManualLiquiditySchedule("code-415", "title-971");
        assertEquals(ManualLiquidityScheduleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ManualLiquiditySchedule item = ManualLiquiditySchedules.newManualLiquiditySchedule("code-415", "title-971");
        try {
            item.moveTo(ManualLiquidityScheduleStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualLiquidityScheduleStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ManualLiquiditySchedule item = ManualLiquiditySchedules.newManualLiquiditySchedule("code-415", "title-971");
        item.setStatus(ManualLiquidityScheduleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualLiquidityScheduleStatus.CREATED), "move");
    }
}
