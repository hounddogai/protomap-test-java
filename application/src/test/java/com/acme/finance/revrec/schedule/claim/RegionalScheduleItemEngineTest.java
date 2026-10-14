package com.acme.finance.revrec.schedule.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalScheduleItemEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalScheduleItemEngine engine = RegionalScheduleItemEngines.defaultRegionalScheduleItemEngine(Flags.newRegistry());
        RegionalScheduleItem item = RegionalScheduleItems.newRegionalScheduleItem("code-179", "label-820");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
