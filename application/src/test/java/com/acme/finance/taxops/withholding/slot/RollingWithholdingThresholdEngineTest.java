package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingWithholdingThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingWithholdingThresholdEngine engine = RollingWithholdingThresholdEngines.defaultRollingWithholdingThresholdEngine(Flags.newRegistry());
        RollingWithholdingThreshold item = RollingWithholdingThresholds.newRollingWithholdingThreshold("code-300", "name-3");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
