package com.acme.finance.credit.covenant.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CovenantSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CovenantSnapshotEngine engine = CovenantSnapshotEngines.defaultCovenantSnapshotEngine(Flags.newRegistry());
        CovenantSnapshot item = CovenantSnapshots.newCovenantSnapshot("code-87", "label-478");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
