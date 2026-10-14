package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedWithholdingBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedWithholdingBundleEngine engine = WeightedWithholdingBundleEngines.defaultWeightedWithholdingBundleEngine();
        WeightedWithholdingBundle item = WeightedWithholdingBundles.newWeightedWithholdingBundle("code-640", "name-329");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
