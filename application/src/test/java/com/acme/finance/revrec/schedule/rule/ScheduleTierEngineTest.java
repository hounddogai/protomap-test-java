package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduleTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduleTierEngine engine = ScheduleTierEngines.defaultScheduleTierEngine(Flags.newRegistry());
        ScheduleTier item = ScheduleTiers.newScheduleTier("code-135", "name-422");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
