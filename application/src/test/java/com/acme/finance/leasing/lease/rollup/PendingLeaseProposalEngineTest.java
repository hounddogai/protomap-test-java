package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingLeaseProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingLeaseProposalEngine engine = PendingLeaseProposalEngines.defaultPendingLeaseProposalEngine();
        PendingLeaseProposal item = PendingLeaseProposals.newPendingLeaseProposal("code-61", "title-51");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
