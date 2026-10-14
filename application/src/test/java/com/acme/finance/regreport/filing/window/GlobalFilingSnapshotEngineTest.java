package com.acme.finance.regreport.filing.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalFilingSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalFilingSnapshotEngine engine = GlobalFilingSnapshotEngines.defaultGlobalFilingSnapshotEngine(Flags.newRegistry());
        GlobalFilingSnapshot item = GlobalFilingSnapshots.newGlobalFilingSnapshot("code-106", "title-173");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
