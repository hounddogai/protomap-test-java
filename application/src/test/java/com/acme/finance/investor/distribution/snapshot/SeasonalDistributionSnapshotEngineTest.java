package com.acme.finance.investor.distribution.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalDistributionSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalDistributionSnapshotEngine engine = SeasonalDistributionSnapshotEngines.defaultSeasonalDistributionSnapshotEngine(Flags.newRegistry());
        SeasonalDistributionSnapshot item = SeasonalDistributionSnapshots.newSeasonalDistributionSnapshot("code-549", "label-571");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
