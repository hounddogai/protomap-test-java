package com.acme.finance.cashmgmt.pool.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PoolBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PoolBaselineEngine engine = PoolBaselineEngines.defaultPoolBaselineEngine(Flags.newRegistry());
        PoolBaseline item = PoolBaselines.newPoolBaseline("code-273", "label-474");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
