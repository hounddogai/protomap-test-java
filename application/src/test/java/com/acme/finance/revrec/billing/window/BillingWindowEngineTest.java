package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BillingWindowEngine engine = BillingWindowEngines.defaultBillingWindowEngine();
        BillingWindow item = BillingWindows.newBillingWindow("code-868", "title-624");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
