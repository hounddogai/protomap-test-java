package com.acme.finance.closeops.periodclose.closewindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictPeriodCloseBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictPeriodCloseBatchEngine engine = StrictPeriodCloseBatchEngines.defaultStrictPeriodCloseBatchEngine(Flags.newRegistry());
        StrictPeriodCloseBatch item = StrictPeriodCloseBatches.newStrictPeriodCloseBatch("code-604", "name-941");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
