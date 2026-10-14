package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredAmortizationSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredAmortizationSnapshotEngine engine = TieredAmortizationSnapshotEngines.defaultTieredAmortizationSnapshotEngine(Flags.newRegistry());
        TieredAmortizationSnapshot item = TieredAmortizationSnapshots.newTieredAmortizationSnapshot("code-635", "name-135");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
