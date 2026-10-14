package com.acme.finance.leasing.amortization.amortizationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultAmortizationCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultAmortizationCycleEngine engine = DefaultAmortizationCycleEngines.defaultDefaultAmortizationCycleEngine(Flags.newRegistry());
        DefaultAmortizationCycle item = DefaultAmortizationCycles.newDefaultAmortizationCycle("code-81", "name-620");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
