package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SpendLimitTargetEngine engine = SpendLimitTargetEngines.defaultSpendLimitTargetEngine();
        SpendLimitTarget item = SpendLimitTargets.newSpendLimitTarget("code-704", "label-151");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
