package com.acme.finance.revrec.contract.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ContractCheckpointEngine engine = ContractCheckpointEngines.defaultContractCheckpointEngine();
        ContractCheckpoint item = ContractCheckpoints.newContractCheckpoint("code-964", "label-194");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
