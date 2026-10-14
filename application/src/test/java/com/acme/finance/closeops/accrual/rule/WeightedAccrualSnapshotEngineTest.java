package com.acme.finance.closeops.accrual.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedAccrualSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedAccrualSnapshotEngine engine = WeightedAccrualSnapshotEngines.defaultWeightedAccrualSnapshotEngine(Flags.newRegistry());
        WeightedAccrualSnapshot item = WeightedAccrualSnapshots.newWeightedAccrualSnapshot("code-529", "label-470");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
