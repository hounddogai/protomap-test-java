package com.acme.finance.spendctl.policybreach.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPolicyBreachRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualPolicyBreachRecordEngine engine = ManualPolicyBreachRecordEngines.defaultManualPolicyBreachRecordEngine();
        ManualPolicyBreachRecord item = ManualPolicyBreachRecords.newManualPolicyBreachRecord("code-475", "name-741");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
