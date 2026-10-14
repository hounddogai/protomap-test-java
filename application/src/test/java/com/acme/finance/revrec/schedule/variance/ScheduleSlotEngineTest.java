package com.acme.finance.revrec.schedule.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduleSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduleSlotEngine engine = ScheduleSlotEngines.defaultScheduleSlotEngine(Flags.newRegistry());
        ScheduleSlot item = ScheduleSlots.newScheduleSlot("code-205", "name-870");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
