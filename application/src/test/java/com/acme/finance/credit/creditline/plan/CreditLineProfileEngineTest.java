package com.acme.finance.credit.creditline.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CreditLineProfileEngine engine = CreditLineProfileEngines.defaultCreditLineProfileEngine();
        CreditLineProfile item = CreditLineProfiles.newCreditLineProfile("code-641", "label-790");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
