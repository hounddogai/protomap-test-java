package com.acme.finance.taxops.filing.filingmanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedFilingEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedFilingEstimateEngine engine = WeightedFilingEstimateEngines.defaultWeightedFilingEstimateEngine(Flags.newRegistry());
        WeightedFilingEstimate item = WeightedFilingEstimates.newWeightedFilingEstimate("code-266", "title-57");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
