package com.acme.finance.revrec.contract.contractagreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingContractAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingContractAgreementEngine engine = RollingContractAgreementEngines.defaultRollingContractAgreementEngine();
        RollingContractAgreement item = RollingContractAgreements.newRollingContractAgreement("code-879", "label-684");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
