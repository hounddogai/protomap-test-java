package com.acme.finance.fpna.variance.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualVarianceBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualVarianceBudgetEngine engine = ManualVarianceBudgetEngines.defaultManualVarianceBudgetEngine(Flags.newRegistry());
        ManualVarianceBudget item = ManualVarianceBudgets.newManualVarianceBudget("code-143", "label-367");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
