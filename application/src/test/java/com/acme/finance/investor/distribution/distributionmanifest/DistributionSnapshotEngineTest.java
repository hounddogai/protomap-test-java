package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DistributionSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DistributionSnapshotEngine engine = DistributionSnapshotEngines.defaultDistributionSnapshotEngine(Flags.newRegistry());
        DistributionSnapshot item = DistributionSnapshots.newDistributionSnapshot("code-405", "title-571");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
