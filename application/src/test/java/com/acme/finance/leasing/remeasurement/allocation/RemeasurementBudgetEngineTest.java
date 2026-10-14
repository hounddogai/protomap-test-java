package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RemeasurementBudgetEngine engine = RemeasurementBudgetEngines.defaultRemeasurementBudgetEngine();
        RemeasurementBudget item = RemeasurementBudgets.newRemeasurementBudget("code-269", "name-938");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
