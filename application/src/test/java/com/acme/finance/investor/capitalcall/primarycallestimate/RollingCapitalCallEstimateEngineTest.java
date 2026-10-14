package com.acme.finance.investor.capitalcall.primarycallestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingCapitalCallEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingCapitalCallEstimateEngine engine = RollingCapitalCallEstimateEngines.defaultRollingCapitalCallEstimateEngine(Flags.newRegistry());
        RollingCapitalCallEstimate item = RollingCapitalCallEstimates.newRollingCapitalCallEstimate("code-72", "label-624");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
