package com.acme.finance.taxops.taxreturn.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingTaxReturnRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingTaxReturnRecordEngine engine = PendingTaxReturnRecordEngines.defaultPendingTaxReturnRecordEngine();
        PendingTaxReturnRecord item = PendingTaxReturnRecords.newPendingTaxReturnRecord("code-895", "title-675");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
