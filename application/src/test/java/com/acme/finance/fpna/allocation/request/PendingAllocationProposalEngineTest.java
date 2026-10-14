package com.acme.finance.fpna.allocation.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingAllocationProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingAllocationProposalEngine engine = PendingAllocationProposalEngines.defaultPendingAllocationProposalEngine();
        PendingAllocationProposal item = PendingAllocationProposals.newPendingAllocationProposal("code-380", "title-970");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
