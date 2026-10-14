package com.acme.finance.investor.fund.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryFundProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryFundProposalEngine engine = PrimaryFundProposalEngines.defaultPrimaryFundProposalEngine();
        PrimaryFundProposal item = PrimaryFundProposals.newPrimaryFundProposal("code-291", "title-499");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
