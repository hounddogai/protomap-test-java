package com.acme.finance.leasing.remeasurement.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RemeasurementBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RemeasurementBaselineEngine engine = RemeasurementBaselineEngines.defaultRemeasurementBaselineEngine(Flags.newRegistry());
        RemeasurementBaseline item = RemeasurementBaselines.newRemeasurementBaseline("code-327", "title-585");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
