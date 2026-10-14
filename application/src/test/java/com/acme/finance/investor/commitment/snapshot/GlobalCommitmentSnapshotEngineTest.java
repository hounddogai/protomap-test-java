package com.acme.finance.investor.commitment.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalCommitmentSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalCommitmentSnapshotEngine engine = GlobalCommitmentSnapshotEngines.defaultGlobalCommitmentSnapshotEngine(Flags.newRegistry());
        GlobalCommitmentSnapshot item = GlobalCommitmentSnapshots.newGlobalCommitmentSnapshot("code-868", "label-418");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
