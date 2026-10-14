package com.acme.finance.fpna.allocation.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AllocationProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationProposalEngine engine = AllocationProposalEngines.defaultAllocationProposalEngine(Flags.newRegistry());
        AllocationProposal item = AllocationProposals.newAllocationProposal("code-810", "name-154");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
