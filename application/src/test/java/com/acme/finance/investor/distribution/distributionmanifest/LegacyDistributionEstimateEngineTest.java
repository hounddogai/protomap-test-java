package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyDistributionEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyDistributionEstimateEngine engine = LegacyDistributionEstimateEngines.defaultLegacyDistributionEstimateEngine(Flags.newRegistry());
        LegacyDistributionEstimate item = LegacyDistributionEstimates.newLegacyDistributionEstimate("code-841", "name-535");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
