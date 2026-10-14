package com.acme.finance.fpna.variance.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VarianceGroupEngine engine = VarianceGroupEngines.defaultVarianceGroupEngine();
        VarianceGroup item = VarianceGroups.newVarianceGroup("code-539", "title-539");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
