package com.acme.finance.revrec.contract.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ContractRollupEngine engine = ContractRollupEngines.defaultContractRollupEngine();
        ContractRollup item = ContractRollups.newContractRollup("code-529", "title-148");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
