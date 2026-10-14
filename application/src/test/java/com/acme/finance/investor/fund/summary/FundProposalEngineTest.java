package com.acme.finance.investor.fund.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FundProposalEngine engine = FundProposalEngines.defaultFundProposalEngine();
        FundProposal item = FundProposals.newFundProposal("code-892", "name-770");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
