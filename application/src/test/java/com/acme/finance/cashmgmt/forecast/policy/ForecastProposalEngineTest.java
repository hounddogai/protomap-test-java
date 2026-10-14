package com.acme.finance.cashmgmt.forecast.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ForecastProposalEngine engine = ForecastProposalEngines.defaultForecastProposalEngine();
        ForecastProposal item = ForecastProposals.newForecastProposal("code-49", "label-734");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
