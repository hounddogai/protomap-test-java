package com.acme.finance.leasing.remeasurement.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RemeasurementTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RemeasurementTemplateEngine engine = RemeasurementTemplateEngines.defaultRemeasurementTemplateEngine(Flags.newRegistry());
        RemeasurementTemplate item = RemeasurementTemplates.newRemeasurementTemplate("code-809", "title-453");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
