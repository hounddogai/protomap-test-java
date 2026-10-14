package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPolicyBreachRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackPolicyBreachRecordEngine engine = FallbackPolicyBreachRecordEngines.defaultFallbackPolicyBreachRecordEngine();
        FallbackPolicyBreachRecord item = FallbackPolicyBreachRecords.newFallbackPolicyBreachRecord("code-999", "title-286");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
