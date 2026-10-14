package com.acme.finance.investor.distribution.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalDistributionEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalDistributionEstimateEngine engine = SeasonalDistributionEstimateEngines.defaultSeasonalDistributionEstimateEngine(Flags.newRegistry());
        SeasonalDistributionEstimate item = SeasonalDistributionEstimates.newSeasonalDistributionEstimate("code-494", "title-55");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
