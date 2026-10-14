package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        EliminationRuleEngine engine = EliminationRuleEngines.defaultEliminationRuleEngine();
        EliminationRule item = EliminationRules.newEliminationRule("code-552", "name-329");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
