package com.acme.finance.investor.fund.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingFundWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingFundWindowEngine engine = RollingFundWindowEngines.defaultRollingFundWindowEngine();
        RollingFundWindow item = RollingFundWindows.newRollingFundWindow("code-92", "name-608");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
