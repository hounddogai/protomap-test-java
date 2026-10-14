package com.acme.finance.spendctl.policybreach.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PolicyBreachSummaryEngine engine = PolicyBreachSummaryEngines.defaultPolicyBreachSummaryEngine();
        PolicyBreachSummary item = PolicyBreachSummaries.newPolicyBreachSummary("code-672", "title-921");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
