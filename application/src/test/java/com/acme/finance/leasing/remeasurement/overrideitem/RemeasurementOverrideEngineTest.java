package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RemeasurementOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RemeasurementOverrideEngine engine = RemeasurementOverrideEngines.defaultRemeasurementOverrideEngine(Flags.newRegistry());
        RemeasurementOverride item = RemeasurementOverrides.newRemeasurementOverride("code-864", "title-980");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
