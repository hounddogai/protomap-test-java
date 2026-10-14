package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCreditLineWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingCreditLineWindowEngine engine = PendingCreditLineWindowEngines.defaultPendingCreditLineWindowEngine();
        PendingCreditLineWindow item = PendingCreditLineWindows.newPendingCreditLineWindow("code-500", "title-521");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
