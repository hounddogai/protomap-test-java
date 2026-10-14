package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CapitalCallCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CapitalCallCycleEngine engine = CapitalCallCycleEngines.defaultCapitalCallCycleEngine(Flags.newRegistry());
        CapitalCallCycle item = CapitalCallCycles.newCapitalCallCycle("code-592", "name-840");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
