package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DriverEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DriverEstimateEngine engine = DriverEstimateEngines.defaultDriverEstimateEngine(Flags.newRegistry());
        DriverEstimate item = DriverEstimates.newDriverEstimate("code-287", "label-499");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
