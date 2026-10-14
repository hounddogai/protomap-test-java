package com.acme.finance.investor.allocation.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AllocationProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationProposalEngine engine = AllocationProposalEngines.defaultAllocationProposalEngine(Flags.newRegistry());
        AllocationProposal item = AllocationProposals.newAllocationProposal("code-177", "name-666");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
