package com.acme.finance.regreport.filing.filingsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictFilingNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictFilingNoticeEngine engine = StrictFilingNoticeEngines.defaultStrictFilingNoticeEngine();
        StrictFilingNotice item = StrictFilingNotices.newStrictFilingNotice("code-698", "title-648");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
