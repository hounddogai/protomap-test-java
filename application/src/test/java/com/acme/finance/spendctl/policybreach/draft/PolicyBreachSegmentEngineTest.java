package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PolicyBreachSegmentEngine engine = PolicyBreachSegmentEngines.defaultPolicyBreachSegmentEngine();
        PolicyBreachSegment item = PolicyBreachSegments.newPolicyBreachSegment("code-632", "label-211");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
