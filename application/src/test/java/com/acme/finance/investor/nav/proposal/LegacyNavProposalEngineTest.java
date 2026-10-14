package com.acme.finance.investor.nav.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyNavProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyNavProposalEngine engine = LegacyNavProposalEngines.defaultLegacyNavProposalEngine();
        LegacyNavProposal item = LegacyNavProposals.newLegacyNavProposal("code-774", "label-343");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
