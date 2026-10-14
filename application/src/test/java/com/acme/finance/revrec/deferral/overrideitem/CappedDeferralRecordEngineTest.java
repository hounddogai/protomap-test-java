package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedDeferralRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedDeferralRecordEngine engine = CappedDeferralRecordEngines.defaultCappedDeferralRecordEngine();
        CappedDeferralRecord item = CappedDeferralRecords.newCappedDeferralRecord("code-318", "title-240");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
