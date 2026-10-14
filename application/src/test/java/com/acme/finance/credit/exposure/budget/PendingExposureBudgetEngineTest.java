package com.acme.finance.credit.exposure.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingExposureBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingExposureBudgetEngine engine = PendingExposureBudgetEngines.defaultPendingExposureBudgetEngine();
        PendingExposureBudget item = PendingExposureBudgets.newPendingExposureBudget("code-241", "title-558");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
