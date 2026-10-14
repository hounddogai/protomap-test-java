package com.acme.finance.cashmgmt.forecast.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualForecastDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualForecastDigestEngine engine = ManualForecastDigestEngines.defaultManualForecastDigestEngine(Flags.newRegistry());
        ManualForecastDigest item = ManualForecastDigests.newManualForecastDigest("code-180", "title-637");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
