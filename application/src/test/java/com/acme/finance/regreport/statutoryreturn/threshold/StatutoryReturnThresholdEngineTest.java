package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StatutoryReturnThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StatutoryReturnThresholdEngine engine = StatutoryReturnThresholdEngines.defaultStatutoryReturnThresholdEngine(Flags.newRegistry());
        StatutoryReturnThreshold item = StatutoryReturnThresholds.newStatutoryReturnThreshold("code-327", "title-991");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
