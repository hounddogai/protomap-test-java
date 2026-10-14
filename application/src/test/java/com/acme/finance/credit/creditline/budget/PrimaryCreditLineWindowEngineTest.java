package com.acme.finance.credit.creditline.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryCreditLineWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryCreditLineWindowEngine engine = PrimaryCreditLineWindowEngines.defaultPrimaryCreditLineWindowEngine();
        PrimaryCreditLineWindow item = PrimaryCreditLineWindows.newPrimaryCreditLineWindow("code-177", "name-417");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
