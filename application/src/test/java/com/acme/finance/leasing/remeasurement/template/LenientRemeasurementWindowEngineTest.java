package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientRemeasurementWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientRemeasurementWindowEngine engine = LenientRemeasurementWindowEngines.defaultLenientRemeasurementWindowEngine(Flags.newRegistry());
        LenientRemeasurementWindow item = LenientRemeasurementWindows.newLenientRemeasurementWindow("code-275", "name-556");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
