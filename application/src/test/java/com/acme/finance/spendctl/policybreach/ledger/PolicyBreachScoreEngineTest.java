package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PolicyBreachScoreEngine engine = PolicyBreachScoreEngines.defaultPolicyBreachScoreEngine();
        PolicyBreachScore item = PolicyBreachScores.newPolicyBreachScore("code-94", "name-291");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
