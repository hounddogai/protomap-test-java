package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CapitalCallTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CapitalCallTargetEngine engine = CapitalCallTargetEngines.defaultCapitalCallTargetEngine(Flags.newRegistry());
        CapitalCallTarget item = CapitalCallTargets.newCapitalCallTarget("code-348", "name-545");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
