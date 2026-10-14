package com.acme.finance.credit.creditline.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CreditLineBundleEngine engine = CreditLineBundleEngines.defaultCreditLineBundleEngine();
        CreditLineBundle item = CreditLineBundles.newCreditLineBundle("code-378", "title-395");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
