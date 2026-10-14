package com.acme.finance.credit.limitbreach.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalLimitBreachSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalLimitBreachSnapshotEngine engine = RegionalLimitBreachSnapshotEngines.defaultRegionalLimitBreachSnapshotEngine();
        RegionalLimitBreachSnapshot item = RegionalLimitBreachSnapshots.newRegionalLimitBreachSnapshot("code-413", "label-468");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
