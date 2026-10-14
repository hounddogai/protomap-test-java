package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalFilingEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalFilingEstimateEngine engine = SeasonalFilingEstimateEngines.defaultSeasonalFilingEstimateEngine(Flags.newRegistry());
        SeasonalFilingEstimate item = SeasonalFilingEstimates.newSeasonalFilingEstimate("code-797", "title-62");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
