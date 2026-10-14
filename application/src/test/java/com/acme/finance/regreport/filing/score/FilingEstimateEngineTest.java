package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingEstimateEngine engine = FilingEstimateEngines.defaultFilingEstimateEngine();
        FilingEstimate item = FilingEstimates.newFilingEstimate("code-335", "title-587");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
