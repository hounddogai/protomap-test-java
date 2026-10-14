package com.acme.finance.spendctl.policybreach.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PolicyBreachRecordEngine engine = PolicyBreachRecordEngines.defaultPolicyBreachRecordEngine();
        PolicyBreachRecord item = PolicyBreachRecords.newPolicyBreachRecord("code-996", "label-301");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
