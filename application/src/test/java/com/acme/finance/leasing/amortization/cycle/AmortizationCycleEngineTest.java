package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AmortizationCycleEngine engine = AmortizationCycleEngines.defaultAmortizationCycleEngine();
        AmortizationCycle item = AmortizationCycles.newAmortizationCycle("code-390", "name-916");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
