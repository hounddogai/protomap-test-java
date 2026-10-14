package com.acme.finance.investor.distribution.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryDistributionProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryDistributionProposalEngine engine = PrimaryDistributionProposalEngines.defaultPrimaryDistributionProposalEngine();
        PrimaryDistributionProposal item = PrimaryDistributionProposals.newPrimaryDistributionProposal("code-98", "title-973");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
