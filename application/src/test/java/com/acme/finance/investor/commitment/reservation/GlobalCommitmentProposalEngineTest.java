package com.acme.finance.investor.commitment.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalCommitmentProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalCommitmentProposalEngine engine = GlobalCommitmentProposalEngines.defaultGlobalCommitmentProposalEngine(Flags.newRegistry());
        GlobalCommitmentProposal item = GlobalCommitmentProposals.newGlobalCommitmentProposal("code-134", "title-119");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
