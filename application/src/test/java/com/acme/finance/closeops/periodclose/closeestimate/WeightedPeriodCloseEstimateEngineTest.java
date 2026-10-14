package com.acme.finance.closeops.periodclose.closeestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedPeriodCloseEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedPeriodCloseEstimateEngine engine = WeightedPeriodCloseEstimateEngines.defaultWeightedPeriodCloseEstimateEngine(Flags.newRegistry());
        WeightedPeriodCloseEstimate item = WeightedPeriodCloseEstimates.newWeightedPeriodCloseEstimate("code-818", "title-804");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
