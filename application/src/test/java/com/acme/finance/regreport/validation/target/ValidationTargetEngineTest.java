package com.acme.finance.regreport.validation.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ValidationTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ValidationTargetEngine engine = ValidationTargetEngines.defaultValidationTargetEngine(Flags.newRegistry());
        ValidationTarget item = ValidationTargets.newValidationTarget("code-201", "label-118");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
