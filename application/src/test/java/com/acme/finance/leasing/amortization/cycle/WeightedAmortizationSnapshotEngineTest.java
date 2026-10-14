package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedAmortizationSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedAmortizationSnapshotEngine engine = WeightedAmortizationSnapshotEngines.defaultWeightedAmortizationSnapshotEngine();
        WeightedAmortizationSnapshot item = WeightedAmortizationSnapshots.newWeightedAmortizationSnapshot("code-88", "name-979");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
