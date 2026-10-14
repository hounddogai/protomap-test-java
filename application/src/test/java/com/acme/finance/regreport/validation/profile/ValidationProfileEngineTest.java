package com.acme.finance.regreport.validation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ValidationProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ValidationProfileEngine engine = ValidationProfileEngines.defaultValidationProfileEngine(Flags.newRegistry());
        ValidationProfile item = ValidationProfiles.newValidationProfile("code-316", "name-458");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
