package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CapitalCallNoticeEngine engine = CapitalCallNoticeEngines.defaultCapitalCallNoticeEngine();
        CapitalCallNotice item = CapitalCallNotices.newCapitalCallNotice("code-613", "label-358");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
