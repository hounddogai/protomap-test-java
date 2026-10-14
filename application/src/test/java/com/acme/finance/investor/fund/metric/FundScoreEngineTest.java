package com.acme.finance.investor.fund.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FundScoreEngine engine = FundScoreEngines.defaultFundScoreEngine();
        FundScore item = FundScores.newFundScore("code-431", "title-988");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
