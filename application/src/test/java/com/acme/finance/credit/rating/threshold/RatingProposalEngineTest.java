package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RatingProposalEngine engine = RatingProposalEngines.defaultRatingProposalEngine();
        RatingProposal item = RatingProposals.newRatingProposal("code-9", "name-216");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
