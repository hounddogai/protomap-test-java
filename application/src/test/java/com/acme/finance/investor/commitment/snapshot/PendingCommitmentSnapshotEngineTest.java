package com.acme.finance.investor.commitment.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingCommitmentSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingCommitmentSnapshotEngine engine = PendingCommitmentSnapshotEngines.defaultPendingCommitmentSnapshotEngine(Flags.newRegistry());
        PendingCommitmentSnapshot item = PendingCommitmentSnapshots.newPendingCommitmentSnapshot("code-885", "title-691");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
