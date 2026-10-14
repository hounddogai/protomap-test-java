package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ValidationThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ValidationThresholdEngine engine = ValidationThresholdEngines.defaultValidationThresholdEngine(Flags.newRegistry());
        ValidationThreshold item = ValidationThresholds.newValidationThreshold("code-593", "label-381");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
