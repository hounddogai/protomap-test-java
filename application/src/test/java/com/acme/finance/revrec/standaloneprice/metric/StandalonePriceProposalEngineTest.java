package com.acme.finance.revrec.standaloneprice.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StandalonePriceProposalEngine engine = StandalonePriceProposalEngines.defaultStandalonePriceProposalEngine();
        StandalonePriceProposal item = StandalonePriceProposals.newStandalonePriceProposal("code-466", "name-401");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
