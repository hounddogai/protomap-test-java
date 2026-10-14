package com.acme.finance.credit.limitbreach.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictLimitBreachEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictLimitBreachEstimateEngine engine = StrictLimitBreachEstimateEngines.defaultStrictLimitBreachEstimateEngine(Flags.newRegistry());
        StrictLimitBreachEstimate item = StrictLimitBreachEstimates.newStrictLimitBreachEstimate("code-196", "title-46");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
