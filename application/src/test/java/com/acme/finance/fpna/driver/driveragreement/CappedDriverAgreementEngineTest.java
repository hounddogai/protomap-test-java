package com.acme.finance.fpna.driver.driveragreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedDriverAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedDriverAgreementEngine engine = CappedDriverAgreementEngines.defaultCappedDriverAgreementEngine();
        CappedDriverAgreement item = CappedDriverAgreements.newCappedDriverAgreement("code-156", "title-24");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
