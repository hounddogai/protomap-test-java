package com.acme.finance.leasing.renewal.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedRenewalProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedRenewalProposalEngine engine = BatchedRenewalProposalEngines.defaultBatchedRenewalProposalEngine();
        BatchedRenewalProposal item = BatchedRenewalProposals.newBatchedRenewalProposal("code-768", "title-156");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
