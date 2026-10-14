package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DistributionProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DistributionProposalEngine engine = DistributionProposalEngines.defaultDistributionProposalEngine(Flags.newRegistry());
        DistributionProposal item = DistributionProposals.newDistributionProposal("code-148", "name-114");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
