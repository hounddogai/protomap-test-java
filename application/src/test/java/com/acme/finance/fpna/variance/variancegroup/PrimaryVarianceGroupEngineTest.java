package com.acme.finance.fpna.variance.variancegroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryVarianceGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryVarianceGroupEngine engine = PrimaryVarianceGroupEngines.defaultPrimaryVarianceGroupEngine();
        PrimaryVarianceGroup item = PrimaryVarianceGroups.newPrimaryVarianceGroup("code-303", "title-668");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
