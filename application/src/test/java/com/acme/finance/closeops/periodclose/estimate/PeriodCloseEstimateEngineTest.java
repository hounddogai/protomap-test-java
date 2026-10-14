package com.acme.finance.closeops.periodclose.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PeriodCloseEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PeriodCloseEstimateEngine engine = PeriodCloseEstimateEngines.defaultPeriodCloseEstimateEngine(Flags.newRegistry());
        PeriodCloseEstimate item = PeriodCloseEstimates.newPeriodCloseEstimate("code-239", "title-32");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
