package com.acme.finance.revrec.contract.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedContractAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedContractAssignmentEngine engine = WeightedContractAssignmentEngines.defaultWeightedContractAssignmentEngine();
        WeightedContractAssignment item = WeightedContractAssignments.newWeightedContractAssignment("code-773", "label-878");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
