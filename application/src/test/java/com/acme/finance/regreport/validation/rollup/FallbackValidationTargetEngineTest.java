package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackValidationTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackValidationTargetEngine engine = FallbackValidationTargetEngines.defaultFallbackValidationTargetEngine(Flags.newRegistry());
        FallbackValidationTarget item = FallbackValidationTargets.newFallbackValidationTarget("code-489", "name-57");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
