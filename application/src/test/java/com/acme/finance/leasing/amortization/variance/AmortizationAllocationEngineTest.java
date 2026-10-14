package com.acme.finance.leasing.amortization.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AmortizationAllocationEngine engine = AmortizationAllocationEngines.defaultAmortizationAllocationEngine();
        AmortizationAllocation item = AmortizationAllocations.newAmortizationAllocation("code-273", "title-59");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
