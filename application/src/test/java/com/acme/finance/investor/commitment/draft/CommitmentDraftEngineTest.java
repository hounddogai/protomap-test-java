package com.acme.finance.investor.commitment.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CommitmentDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CommitmentDraftEngine engine = CommitmentDraftEngines.defaultCommitmentDraftEngine(Flags.newRegistry());
        CommitmentDraft item = CommitmentDrafts.newCommitmentDraft("code-203", "label-236");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
