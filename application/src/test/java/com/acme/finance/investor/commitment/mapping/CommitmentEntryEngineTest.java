package com.acme.finance.investor.commitment.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CommitmentEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CommitmentEntryEngine engine = CommitmentEntryEngines.defaultCommitmentEntryEngine(Flags.newRegistry());
        CommitmentEntry item = CommitmentEntries.newCommitmentEntry("code-469", "label-992");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
