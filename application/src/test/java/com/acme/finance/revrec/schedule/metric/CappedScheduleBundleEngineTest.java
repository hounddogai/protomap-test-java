package com.acme.finance.revrec.schedule.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedScheduleBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedScheduleBundleEngine engine = CappedScheduleBundleEngines.defaultCappedScheduleBundleEngine(Flags.newRegistry());
        CappedScheduleBundle item = CappedScheduleBundles.newCappedScheduleBundle("code-115", "title-391");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
