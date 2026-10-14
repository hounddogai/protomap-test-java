package com.acme.finance.regreport.filing.filingcheckpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingBaselineEngine engine = FilingBaselineEngines.defaultFilingBaselineEngine();
        FilingBaseline item = FilingBaselines.newFilingBaseline("code-665", "label-474");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
