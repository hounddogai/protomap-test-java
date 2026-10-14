package com.acme.finance.revrec.contract.contractagreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ContractPreferenceEngine engine = ContractPreferenceEngines.defaultContractPreferenceEngine();
        ContractPreference item = ContractPreferences.newContractPreference("code-916", "title-780");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
