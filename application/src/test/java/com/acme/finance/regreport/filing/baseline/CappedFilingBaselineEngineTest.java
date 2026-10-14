package com.acme.finance.regreport.filing.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedFilingBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedFilingBaselineEngine engine = CappedFilingBaselineEngines.defaultCappedFilingBaselineEngine();
        CappedFilingBaseline item = CappedFilingBaselines.newCappedFilingBaseline("code-749", "name-645");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
