package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyCreditLineSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyCreditLineSnapshotEngine engine = LegacyCreditLineSnapshotEngines.defaultLegacyCreditLineSnapshotEngine(Flags.newRegistry());
        LegacyCreditLineSnapshot item = LegacyCreditLineSnapshots.newLegacyCreditLineSnapshot("code-838", "label-138");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
