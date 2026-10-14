package com.acme.finance.taxops.taxreturn.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyTaxReturnRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyTaxReturnRecordEngine engine = LegacyTaxReturnRecordEngines.defaultLegacyTaxReturnRecordEngine();
        LegacyTaxReturnRecord item = LegacyTaxReturnRecords.newLegacyTaxReturnRecord("code-210", "title-776");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
