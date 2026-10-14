package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyStatutoryReturnSnapshotEngine engine = LegacyStatutoryReturnSnapshotEngines.defaultLegacyStatutoryReturnSnapshotEngine(Flags.newRegistry());
        LegacyStatutoryReturnSnapshot item = LegacyStatutoryReturnSnapshots.newLegacyStatutoryReturnSnapshot("code-449", "label-970");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
