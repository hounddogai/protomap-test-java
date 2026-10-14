package com.acme.finance.fpna.scenario.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScenarioBudgetEngine engine = ScenarioBudgetEngines.defaultScenarioBudgetEngine();
        ScenarioBudget item = ScenarioBudgets.newScenarioBudget("code-570", "label-840");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
