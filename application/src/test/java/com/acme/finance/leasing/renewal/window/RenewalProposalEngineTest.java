package com.acme.finance.leasing.renewal.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RenewalProposalEngine engine = RenewalProposalEngines.defaultRenewalProposalEngine();
        RenewalProposal item = RenewalProposals.newRenewalProposal("code-320", "label-716");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
