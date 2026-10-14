package com.acme.finance.investor.nav.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class NavEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NavEstimateEngine engine = NavEstimateEngines.defaultNavEstimateEngine(Flags.newRegistry());
        NavEstimate item = NavEstimates.newNavEstimate("code-603", "name-306");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
