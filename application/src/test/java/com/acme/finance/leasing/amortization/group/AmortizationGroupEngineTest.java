package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AmortizationGroupEngine engine = AmortizationGroupEngines.defaultAmortizationGroupEngine();
        AmortizationGroup item = AmortizationGroups.newAmortizationGroup("code-206", "title-917");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
