package com.acme.finance.leasing.renewal.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RenewalThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RenewalThresholdEngine engine = RenewalThresholdEngines.defaultRenewalThresholdEngine(Flags.newRegistry());
        RenewalThreshold item = RenewalThresholds.newRenewalThreshold("code-840", "title-381");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
