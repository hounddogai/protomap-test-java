package com.acme.finance.investor.nav.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualNavRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualNavRecordEngine engine = ManualNavRecordEngines.defaultManualNavRecordEngine();
        ManualNavRecord item = ManualNavRecords.newManualNavRecord("code-712", "name-572");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
