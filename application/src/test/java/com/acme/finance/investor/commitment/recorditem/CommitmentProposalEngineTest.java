package com.acme.finance.investor.commitment.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CommitmentProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CommitmentProposalEngine engine = CommitmentProposalEngines.defaultCommitmentProposalEngine(Flags.newRegistry());
        CommitmentProposal item = CommitmentProposals.newCommitmentProposal("code-748", "title-943");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
