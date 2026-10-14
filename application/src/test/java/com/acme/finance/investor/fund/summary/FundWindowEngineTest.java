package com.acme.finance.investor.fund.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FundWindowEngine engine = FundWindowEngines.defaultFundWindowEngine();
        FundWindow item = FundWindows.newFundWindow("code-485", "label-666");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
