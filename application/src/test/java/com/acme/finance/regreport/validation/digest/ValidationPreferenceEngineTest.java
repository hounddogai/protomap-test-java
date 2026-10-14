package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ValidationPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ValidationPreferenceEngine engine = ValidationPreferenceEngines.defaultValidationPreferenceEngine(Flags.newRegistry());
        ValidationPreference item = ValidationPreferences.newValidationPreference("code-977", "label-428");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
