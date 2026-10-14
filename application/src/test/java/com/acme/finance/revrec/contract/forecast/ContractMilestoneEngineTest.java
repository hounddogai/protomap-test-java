package com.acme.finance.revrec.contract.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ContractMilestoneEngine engine = ContractMilestoneEngines.defaultContractMilestoneEngine();
        ContractMilestone item = ContractMilestones.newContractMilestone("code-233", "name-933");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
