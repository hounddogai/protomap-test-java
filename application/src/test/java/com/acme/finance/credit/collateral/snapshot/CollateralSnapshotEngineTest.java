package com.acme.finance.credit.collateral.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CollateralSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CollateralSnapshotEngine engine = CollateralSnapshotEngines.defaultCollateralSnapshotEngine(Flags.newRegistry());
        CollateralSnapshot item = CollateralSnapshots.newCollateralSnapshot("code-302", "label-390");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
