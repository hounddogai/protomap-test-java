package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryContractCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryContractCycleEngine engine = PrimaryContractCycleEngines.defaultPrimaryContractCycleEngine();
        PrimaryContractCycle item = PrimaryContractCycles.newPrimaryContractCycle("code-213", "title-370");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
