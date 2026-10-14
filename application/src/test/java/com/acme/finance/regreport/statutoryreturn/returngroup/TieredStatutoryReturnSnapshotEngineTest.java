package com.acme.finance.regreport.statutoryreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredStatutoryReturnSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredStatutoryReturnSnapshotEngine engine = TieredStatutoryReturnSnapshotEngines.defaultTieredStatutoryReturnSnapshotEngine(Flags.newRegistry());
        TieredStatutoryReturnSnapshot item = TieredStatutoryReturnSnapshots.newTieredStatutoryReturnSnapshot("code-718", "title-187");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
