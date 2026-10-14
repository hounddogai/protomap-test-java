package com.acme.finance.taxops.filing.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredFilingAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredFilingAgreementEngine engine = TieredFilingAgreementEngines.defaultTieredFilingAgreementEngine();
        TieredFilingAgreement item = TieredFilingAgreements.newTieredFilingAgreement("code-799", "name-14");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
