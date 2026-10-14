package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CreditLineWindowEngine engine = CreditLineWindowEngines.defaultCreditLineWindowEngine();
        CreditLineWindow item = CreditLineWindows.newCreditLineWindow("code-351", "name-986");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
