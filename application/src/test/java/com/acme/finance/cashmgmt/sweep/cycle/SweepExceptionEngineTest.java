package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SweepExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SweepExceptionEngine engine = SweepExceptionEngines.defaultSweepExceptionEngine(Flags.newRegistry());
        SweepException item = SweepExceptions.newSweepException("code-34", "name-525");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
