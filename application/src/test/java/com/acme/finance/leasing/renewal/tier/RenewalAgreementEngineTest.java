package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RenewalAgreementEngine engine = RenewalAgreementEngines.defaultRenewalAgreementEngine();
        RenewalAgreement item = RenewalAgreements.newRenewalAgreement("code-445", "name-880");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
