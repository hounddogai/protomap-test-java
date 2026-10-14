package com.acme.finance.leasing.amortization.amortizationdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyAmortizationRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyAmortizationRecordEngine engine = LegacyAmortizationRecordEngines.defaultLegacyAmortizationRecordEngine();
        LegacyAmortizationRecord item = LegacyAmortizationRecords.newLegacyAmortizationRecord("code-732", "title-509");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
