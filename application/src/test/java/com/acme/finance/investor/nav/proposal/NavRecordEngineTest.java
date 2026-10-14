package com.acme.finance.investor.nav.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NavRecordEngine engine = NavRecordEngines.defaultNavRecordEngine();
        NavRecord item = NavRecords.newNavRecord("code-309", "label-559");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
