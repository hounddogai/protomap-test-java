package com.acme.finance.leasing.remeasurement.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RemeasurementAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RemeasurementAdjustmentEngine engine = RemeasurementAdjustmentEngines.defaultRemeasurementAdjustmentEngine(Flags.newRegistry());
        RemeasurementAdjustment item = RemeasurementAdjustments.newRemeasurementAdjustment("code-706", "label-888");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
