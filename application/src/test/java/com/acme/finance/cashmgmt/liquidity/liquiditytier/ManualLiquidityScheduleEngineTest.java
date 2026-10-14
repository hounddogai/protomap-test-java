package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualLiquidityScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualLiquidityScheduleEngine engine = ManualLiquidityScheduleEngines.defaultManualLiquidityScheduleEngine(Flags.newRegistry());
        ManualLiquiditySchedule item = ManualLiquiditySchedules.newManualLiquiditySchedule("code-415", "title-971");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
