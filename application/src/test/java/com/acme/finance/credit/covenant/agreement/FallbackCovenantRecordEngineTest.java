package com.acme.finance.credit.covenant.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackCovenantRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackCovenantRecordEngine engine = FallbackCovenantRecordEngines.defaultFallbackCovenantRecordEngine();
        FallbackCovenantRecord item = FallbackCovenantRecords.newFallbackCovenantRecord("code-900", "title-191");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
