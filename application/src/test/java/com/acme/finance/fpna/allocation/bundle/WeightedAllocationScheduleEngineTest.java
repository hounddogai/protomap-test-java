package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedAllocationScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedAllocationScheduleEngine engine = WeightedAllocationScheduleEngines.defaultWeightedAllocationScheduleEngine(Flags.newRegistry());
        WeightedAllocationSchedule item = WeightedAllocationSchedules.newWeightedAllocationSchedule("code-416", "name-717");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
