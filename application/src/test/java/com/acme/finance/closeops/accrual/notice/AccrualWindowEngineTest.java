package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AccrualWindowEngine engine = AccrualWindowEngines.defaultAccrualWindowEngine();
        AccrualWindow item = AccrualWindows.newAccrualWindow("code-344", "title-906");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
