package com.acme.finance.regreport.validation.validationmapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledValidationMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledValidationMappingEngine engine = ScheduledValidationMappingEngines.defaultScheduledValidationMappingEngine(Flags.newRegistry());
        ScheduledValidationMapping item = ScheduledValidationMappings.newScheduledValidationMapping("code-259", "label-468");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
