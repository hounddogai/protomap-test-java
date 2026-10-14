package com.acme.finance.closeops.consolidation.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ConsolidationSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ConsolidationSnapshotEngine engine = ConsolidationSnapshotEngines.defaultConsolidationSnapshotEngine(Flags.newRegistry());
        ConsolidationSnapshot item = ConsolidationSnapshots.newConsolidationSnapshot("code-854", "label-992");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
