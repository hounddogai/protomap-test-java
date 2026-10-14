package com.acme.finance.revrec.contract.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ContractRuleEngine engine = ContractRuleEngines.defaultContractRuleEngine();
        ContractRule item = ContractRules.newContractRule("code-604", "title-33");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
